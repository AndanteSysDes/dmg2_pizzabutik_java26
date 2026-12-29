package server.model.order;

import server.model.product.Product;
import server.model.product.ProductFactory;
import server.model.product.ProductMenu;
import shared.JsonCodec;
import shared.OrderStatus;
import shared.ProductSize;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public enum ReceiptRepository {
    INSTANCE;

    private static final Logger LOGGER = Logger.getLogger(ReceiptRepository.class.getName());
    private final Path file = Path.of("data", "receipts.jsonl");
    private final Object lock = new Object();

    public boolean writeReceipt(Order order) {
        if (order == null) {
            return false;
        }
        return writeReceipt(order, order.calculateTotalPrice());
    }

    public boolean writeReceipt(Order order, double totalPrice) {
        if (order == null) {
            return false;
        }

        ReceiptRecord record = toReceiptRecord(order, totalPrice);
        String jsonLine = JsonCodec.serialize(record) + System.lineSeparator();
        synchronized (lock) {
            try {
                Path parent = file.getParent();
                if (parent != null) {
                    Files.createDirectories(parent);
                }
                Files.writeString(file, jsonLine, StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                return true;
            } catch (IOException e) {
                LOGGER.log(Level.SEVERE, "Failed to write receipt for order " + order.getId(), e);
                return false;
            }
        }
    }

    public List<Order> readAllReceipts() {
        synchronized (lock) {
            if (!Files.exists(file)) {
                return List.of();
            }

            List<Order> orders = new ArrayList<>();
            int lineNumber = 0;
            try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    lineNumber++;
                    if (line.isBlank()) {
                        continue;
                    }
                    try {
                        ReceiptRecord record = JsonCodec.deserialize(line, ReceiptRecord.class);
                        if (record == null) {
                            LOGGER.warning("Skipping null receipt record at line " + lineNumber);
                            continue;
                        }
                        Order order = toOrder(record, lineNumber);
                        if (order != null) {
                            orders.add(order);
                        }
                    } catch (RuntimeException e) {
                        LOGGER.log(Level.WARNING, "Skipping malformed receipt at line " + lineNumber, e);
                    }
                }
            } catch (IOException e) {
                LOGGER.log(Level.SEVERE, "Failed to read receipts file: " + file, e);
                return List.of();
            }
            return orders;
        }
    }

    private record ReceiptItemRecord(
            String productMenu,
            String productSize,
            int quantity,
            double pricePerItem
    ) {}

    private record ReceiptRecord(
            int orderId,
            Instant timestamp,
            double totalPrice,
            List<ReceiptItemRecord> orderItems
    ) {}

    private ReceiptRecord toReceiptRecord(Order order, double totalPrice) {
        List<ReceiptItemRecord> items = order.getItems().stream()
                .map(item -> new ReceiptItemRecord(
                        item.getProduct().getType().name(),
                        item.getProduct().getSize().name(),
                        item.getQuantity(),
                        item.calculatePrice() // item.getProduct().getPrice() if price for 1 product is wanted
                ))
                .toList();

        return new ReceiptRecord(
                order.getId(),
                Instant.now(),
                totalPrice,
                items
        );
    }

    private Order toOrder(ReceiptRecord record, int lineNumber) {
        Order order = new Order(record.orderId());
        if (record.totalPrice() < 0) {
            order.changeStatus(OrderStatus.CANCELLED);
        }
        if (record.orderItems() == null) {
            return order;
        }
        for (ReceiptItemRecord item : record.orderItems()) {
            if (item == null) {
                continue;
            }
            try {
                ProductMenu menu = ProductMenu.valueOf(item.productMenu());
                ProductSize size = ProductSize.valueOf(item.productSize());
                Product product = ProductFactory.getProduct(menu, size);
                if (product == null) {
                    LOGGER.warning("Unknown product at line " + lineNumber + ": " + menu + " / " + size);
                    continue;
                }
                order.addOrderItem(new OrderItem(record.orderId(), product, item.quantity()));
            } catch (IllegalArgumentException e) {
                LOGGER.log(Level.WARNING, "Unknown enum value in receipt at line " + lineNumber, e);
            }
        }
        return order;
    }
}
