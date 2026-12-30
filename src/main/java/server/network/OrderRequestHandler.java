package server.network;

import server.model.order.Order;
import server.model.order.OrderItem;
import server.model.order.OrderService;
import shared.*;
import tools.jackson.databind.JsonNode;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class OrderRequestHandler implements Runnable {
    // TODO Doc add
    private final Socket socket;
    private OrderService orderService;
    private static List<MenuResponseDTO> menuCache;

    public OrderRequestHandler(Socket socket, OrderService orderService) {
        this.socket = socket;
        this.orderService = orderService;
        if(menuCache == null) {
            menuCache = new CopyOnWriteArrayList<>(orderService.getMenu());
        }
    }

    @Override
    public void run() {

        try(Socket client = socket){
            BufferedReader in = new BufferedReader
                    (new InputStreamReader
                            (client.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter out = new PrintWriter
                    (client.getOutputStream(), true, StandardCharsets.UTF_8);

            String request;

            while((request = in.readLine()) != null) {
                JsonNode root = JsonCodec.readTree(request);

                Protocol protocol = getProtocol(root);
                if(protocol == null){
                    Map<String, String> message = new HashMap<>();
                    message.put("error", "Invalid request");
                    String messageJson = JsonCodec.serialize(message);
                    out.println(messageJson);
                    continue;
                }

                String response = createJsonResponse(protocol, root);

                out.println(response);
                return;
            }

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }

    // TODO These methods should be private.
    // TODO Doc add
    private Protocol getProtocol(JsonNode node){
        Protocol protocol;
        try {
            protocol = Protocol.valueOf(node.get("protocol").asText());
            return protocol;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    // TODO Doc add
    private String createJsonResponse(Protocol protocol, JsonNode root) {

        String response = switch (protocol) {
            case MENU_REQUEST -> {
                List<MenuResponseDTO> menuResponseDTOS = handleMenuRequest();
                yield JsonCodec.serialize(menuResponseDTOS);
            }
            case CREATE_ORDER -> {
                OrderRequestDTO request = JsonCodec.deserialize(root, OrderRequestDTO.class);
                OrderResponseDTO responseDTO = handleCreateOrder(request);
                yield JsonCodec.serialize(responseDTO);
            }
            case ACTIVE_ORDER_REQUEST -> {
                List<OrderResponseDTO> activeOrders = handleActiveOrdersRequest();
                yield JsonCodec.serialize(activeOrders);
            }
            default -> {
                Map<String, String> message = new HashMap<>();
                message.put("error", "Invalid request");
                yield JsonCodec.serialize(message);
            }
        };

        return response;
    }

    private List<MenuResponseDTO> handleMenuRequest(){
        if(menuCache == null) {
            menuCache = new CopyOnWriteArrayList<>(orderService.getMenu());
        }
        return menuCache;
    }

    private OrderResponseDTO handleCreateOrder(OrderRequestDTO request){
        String successMessage = "Order created successfully";
        String errorMessage;
        Order order;
        OrderResponseDTO response;

        try{
            order = orderService.createOrder(request);
        } catch (NullPointerException e){
            errorMessage = e.getMessage();

            response = new OrderResponseDTO(
                    0,
                    null,
                    false,
                    errorMessage,
                    null
            );
            return response;

        } catch (IllegalArgumentException e) {
            errorMessage = e.getMessage();

            response = new OrderResponseDTO(
                    0,
                    null,
                    false,
                    errorMessage,
                    null
            );
            return response;
        }

        response = new OrderResponseDTO(
                order.getId(),
                order.getStatus(),
                true,
                successMessage,
                request.data()
        );

        return response;

    }

    private List<OrderResponseDTO> handleActiveOrdersRequest(){
        // TODO I'd like to have a dedicated DTO.
        List<OrderResponseDTO> response = new ArrayList<>();
        List<Order> activeOrders = orderService.getActiveOrders();

        if(activeOrders == null){
            OrderResponseDTO dto = new OrderResponseDTO(
                    -1,
                    null,
                    false,
                    "Unable to retrieve order data",
                    null
            );
            response.add(dto);
            return response;
        }

        if(activeOrders.size() == 0){
            OrderResponseDTO dto = new OrderResponseDTO(
                    -1,
                    null,
                    true,
                    "There are currently no active orders.",
                    null
            );
            response.add(dto);
            return response;
        }

        for(Order order : activeOrders){
            OrderResponseDTO dto = new OrderResponseDTO(
                    order.getId(),
                    order.getStatus(),
                    true,
                    "",
                    convertOrderItemsToDTOs(order.getItems())
            );
            response.add(dto);
        }
        return response;

    }

    // TODO Doc add
    private List<OrderItemDTO> convertOrderItemsToDTOs(List<OrderItem> items){
        List<OrderItemDTO> dtos = new ArrayList<>();

        for( OrderItem item : items){
            OrderItemDTO itemDTO = new OrderItemDTO(
                    item.getProduct().getType().getMenuId(),
                    item.getProduct().getSize(),
                    item.getQuantity());
            dtos.add(itemDTO);
        }
        return dtos;
    }
}
