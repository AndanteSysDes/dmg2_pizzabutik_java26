package server.staff;

import server.model.order.OrderService;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StaffServer {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        OrderService service = new OrderService();
        StaffView view = new StaffView(scanner);
        StaffController controller = new StaffController(service, view);

        controller.start();

    }

}
