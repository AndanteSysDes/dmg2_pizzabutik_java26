package client;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import shared.MenuResponseDTO;
import shared.ProductSize;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class CustomerClientTest {

    private ServerSocket server;
    private ExecutorService pool;
    private CustomerClient client;

    @BeforeEach
    void setUp() throws IOException {
        server = new ServerSocket(8080);
        server.setSoTimeout(3000);

        pool = Executors.newSingleThreadExecutor();
        client = new CustomerClient();
    }

    @AfterEach
    void tearDown() throws Exception {
        try {
            if (server != null) {
                server.close();
            }
        } finally {
            if (pool != null) {
                pool.shutdownNow();
                pool.awaitTermination(5, TimeUnit.SECONDS);
            }
        }
    }

    @Test
    void requestMenuTest() throws Exception {
        // Arrange
        HashMap<ProductSize, Double> priceMap = new HashMap<>(Map.of(
                ProductSize.S, 100.0,
                ProductSize.M, 130.0,
                ProductSize.L, 130.0
        ));

        List<String> ingredients = List.of("Banana", "Chicken");

        MenuResponseDTO expectedMenu = new MenuResponseDTO(
                9999, "OstPizza", priceMap, ingredients
        );

        String responseJson = """
            [{"menuId":9999,"productName":"OstPizza","priceMap":{"S":100.0,"M":130.0,"L":130.0},"ingredients":["Banana","Chicken"]}]
            """.strip();

        // Start the stub server asynchronously with a predefined response.
        Future<String> task = startStubServer(responseJson);

        // Act
        List<MenuResponseDTO> result = client.requestMenu();

        // Assert
        assertNotNull(result);
        assertEquals(List.of(expectedMenu), result);

        // Verify that the client sends the correct request to the server.
        // Wait up to 3 seconds for the request received by the stub server.
        assertEquals(
                "{\"protocol\":\"MENU_REQUEST\"}",
                task.get(3, TimeUnit.SECONDS)
        );
    }

    // TODO: Write tests for the other methods.



    @Test
    void serverDisconnectedTest() throws Exception {
        Future<String> task = startStubServer(null);

        assertNull(client.requestMenu());

        task.get(3, TimeUnit.SECONDS);
    }


    // Start a stub server in a separate thread.
    // Return a Future to retrieve the received request later.
    private Future<String> startStubServer(String response) {
        return pool.submit(new StubServer(server, response));
    }

    // A test server that simulates the real server.
    // Receives a client request and sends a predefined response.
    // Returns the received request for verification in the test.
    private static class StubServer implements Callable<String> {

        private final ServerSocket server;
        private final String response;

        public StubServer(ServerSocket server, String response) {
            this.server = server;
            this.response = response;
        }

        @Override
        public String call() throws IOException {

            try (Socket socket = server.accept()) {

                socket.setSoTimeout(3000);

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);

                String request = in.readLine();

                if (response != null) {
                    out.println(response);
                }

                return request;
            }
        }
    }
}