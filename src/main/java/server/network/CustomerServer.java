package server.network;

import server.model.order.OrderService;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CustomerServer {
    private static final int PORT = 8080;

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(10);
        // TODO : want to discuss. It's better to have just one OrderService instance. maybe?
        OrderService orderService = new OrderService();

        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Server started on port " + PORT);

            while (true) {
                Socket clientSocket = server.accept();
//                OrderService orderService = new OrderService();
                OrderRequestHandler handler = new OrderRequestHandler(clientSocket, orderService);
                pool.execute(handler);

            }

        } catch (IOException e){
            System.out.println("Server error: " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    }
}
