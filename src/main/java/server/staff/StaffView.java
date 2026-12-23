package server.staff;

import server.model.order.Order;
import shared.OrderStatus;

import java.util.List;
import java.util.Scanner;

public class StaffView {
    private Scanner in;

    public StaffView(Scanner in) {
        this.in = in;
    }

    public void showWelcome(){
        System.out.println("Välkommen!");
    }
    public void showStaffMenu(){
        System.out.println("\n" +
                "++++++++++++++++++++++++++++++++++++++");
        System.out.println("Välj följande meny:\n" +
                "1. Visa aktiva beställningar\n" +
                "2. Ändra orderstatus\n" +
                "0. Avsluta systemet\n"
        );

    }
    public void showActiveOrders(List<Order> orders){
        System.out.println("========Pågående beställningar========");
        for(Order order : orders){
            System.out.println(order);
        }
        System.out.println("======================================");
    }
    public void showOrderDetails(Order order){
        System.out.println("--------Beställningen Detaljer--------");
        System.out.println(order);
        System.out.println("--------------------------------------");
    }

    public int promptStaffMenuNumber(){
        int input;
        while(true){
            System.out.print("Ange menynummer: ");
            input = inputNumber(0, 2);

            if(input != -1){
                break;
            }
        }
        return input;
    }

    public int promptOrderId(){
        int input;
        while(true){
            System.out.print("Ange det order-ID för vilket du vill ändra status (Avbryt -> skriv 0) : ");
            input = inputNumber();
            if(input >= 0){
                break;
            }
        }
        return input;
    }

    public OrderStatus promptOrderStatus()throws IllegalStateException{
        int statusNumber;

        while(true){
            System.out.println("Välj följande status:\n" +
                    "1. ORDERED" + "  - Beställningar där tillagningen ännu inte har påbörjats\n" +
                    "2. PREPARING" + "  - Beställningar under tillagning\n" +
                    "3. READY" + "  - Beställningar som är färdiglagade och väntar på att hämtas av kunden\n" +
                    "4. COMPLETED" + "  - Beställningar där hämtningen av kunden har slutförts\n" +
                    "5. CANCELED" + "  - Beställningar som kräver återbetalning\n"
            );
            System.out.print("Ange statusnummer (Avbryt -> skriv 0) : ");
            statusNumber = inputNumber(0, 5);

            if(statusNumber != -1){
                break;
            }
        }

        return null;

        //TODO
//        return switch (statusNumber){
//            case 0 -> null;
//            case 1 -> OrderStatus.ORDERED;
//            case 2 -> OrderStatus.PREPARING;
//            case 3 -> OrderStatus.COMPLETED;
//            case 4 -> OrderStatus.READY;
//            case 5 -> OrderStatus.CANCELED;
//            default -> throw new IllegalStateException("Unexpected value: " + statusNumber);
//        };
    }

    private int inputNumber(){
        int input;
        try {
            input = Integer.parseInt(in.nextLine().strip());
        } catch (NumberFormatException e) {
            System.out.println("Ogiltig inmatning. Ange siffror.");
            input = -1;
        }
        return input;
    }

    private int inputNumber(int firstNumber, int lastNumber){
        int input = inputNumber();
        if(input == -1){
            return input;
        }

        if(input < firstNumber || input > lastNumber){
            System.out.println("Ogiltig siffror. Ange siffror mellan " + firstNumber + " och " + lastNumber +".");
            input = -1;
        }

        return input;
    }

    public void showMessage(String message){
        System.out.println(message);
    }

}
