package client;

import shared.*;
import tools.jackson.core.type.TypeReference;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerClient {
    private static final String HOST = "localhost";
    private static final int PORT = 8080;

    public List<MenuResponseDTO> requestMenu(){
            Map<String, Protocol> requestObject = new HashMap<>(Map.of(
                    "protocol", Protocol.MENU_REQUEST
            ));

            String response = executeRequest(requestObject);

            if (response == null){
                return null;
            }

            List<MenuResponseDTO> menu = JsonCodec.deserialize(
                    response,
                    new TypeReference<List<MenuResponseDTO>>() {}
            );
            return menu;
    }

    public OrderResponseDTO sendOrder(OrderRequestDTO request){
            String response = executeRequest(request);

            if (response == null){
                return null;
            }

            OrderResponseDTO orderResponse = JsonCodec.deserialize(response, OrderResponseDTO.class);
            return orderResponse;

    }

    public List<OrderResponseDTO> requestActiveOrders(){
            Map<String, Protocol> requestObject = new HashMap<>(Map.of(
                    "protocol", Protocol.ACTIVE_ORDER_REQUEST
            ));

            String response = executeRequest(requestObject);

            if (response == null){
                return null;
            }

            List<OrderResponseDTO> orderResponses = JsonCodec.deserialize(
                    response,
                    new TypeReference<List<OrderResponseDTO>>() {}
            );

            return orderResponses;
    }

    // TODO Doc add
    private String executeRequest(Object request){
        try(Socket socket = new Socket(HOST,PORT)) {
            PrintWriter out = new PrintWriter
                    (socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader
                    (new InputStreamReader(socket.getInputStream()));

            String requestJson = JsonCodec.serialize(request);
            out.println(requestJson);
            String response = in.readLine();

            if (response == null){
                throw new IOException("Server is closed.");
            }

            return response;

        } catch (IOException e){
            System.out.println("Client failed to connect: " + e.getMessage());
            return null;
        }
    }
}
