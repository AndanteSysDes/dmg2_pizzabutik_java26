package server.staff;

import server.model.order.ActiveOrderRepository;
import server.model.order.Order;
import server.model.order.OrderService;
import shared.OrderStatus;

import java.util.ArrayList;
import java.util.List;

public class StaffController {
    private OrderService orderService;
    private StaffView view;

    public StaffController(OrderService orderService, StaffView view) {
        this.orderService = orderService;
        this.view = view;
    }

    public void start(){
        view.showWelcome();
        while(true){
            view.showStaffMenu();
            int menuInput = view.promptStaffMenuNumber();
            switch(menuInput){
                case 0 -> System.exit(0);
                case 1 -> showActiveOrders();
                case 2 -> updateOrderStatus();
                default -> view.showMessage("Ogiltig val. Försök igen.");

            }

        }
    }

    private void showActiveOrders(){
        // TODO OrderService need to implement getActiveOrders().
//        List<Order> orders = OrderService.getActiveOrders();
        List<Order> orders = new ArrayList<>();
        view.showActiveOrders(orders);
    }
    private void updateOrderStatus(){
        int orderId = view.promptOrderId();
        if(orderId == 0){
            System.out.println("Åtgärden har avbrutits");
            return;
        }

        // TODO
//        Order order = OrderService.getOrder(orderId);
        Order order = new Order();

        if(order == null){
            view.showMessage("Inga aktiva beställningar hittades.");
            return;
        }

        showOrderDetails(order);
        boolean statusChanged = false;


        while(!statusChanged){
            try {
                OrderStatus latestStatus = view.promptOrderStatus();

                if(latestStatus == null){
                    System.out.println(" // TEST MODE : always it is canceled until we have concrete OrderStatus. ");
                    view.showMessage("Åtgärden har avbrutits");
                    return;
                }

                // TODO
//                statusChanged = orderService.changeOrderStatus(orderId, latestStatus);
                statusChanged = true;

                if(statusChanged == true){
                    break;
                }

                view.showMessage("Det gick inte att ändra statusen. Försök igen.");
            } catch(IllegalStateException e){
                view.showMessage("Ogiltig val. Försök igen.");
            }
        }

        view.showMessage("Statusändringen har genomförts.");

    }

    private void showOrderDetails(Order order){
        view.showOrderDetails(order);
    }

    private void printReceipt(){
        // TODO > Is this method needed?
    }



//    static List<String> getStaffMenu() {
//        List<String> staffMenu = new ArrayList<>();
//        staffMenu.add("Visa aktiva beställningar");
//        staffMenu.add("Ändra orderstatus");
//        return staffMenu;
//    }
//
//    static List<String> getOrderStatusList() {
//        List<String> statusList = new ArrayList<>();
//    }
}
