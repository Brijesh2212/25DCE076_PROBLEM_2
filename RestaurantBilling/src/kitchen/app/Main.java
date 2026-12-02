package kitchen.app;
import kitchen.model.*;
public class Main {
    public static void main(String[] args) {
        DaySales sales = new DaySales();
        Counter[] counters = new Counter[2];
        counters[0] = new DineInCounter(
            new String[]{"Pizza", "Soup", "Sushi", "Pasta"},
            sales
        );
        counters[1] = new OnlineCounter(
            new String[]{"Soup", "Pasta", "Burger", "Pizza"},
            sales
        );
        Thread t1 = new Thread(counters[0], counters[0].getName());
        Thread t2 = new Thread(counters[1], counters[1].getName());
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } 
        catch (InterruptedException e) {
            System.out.println(e.getMessage());
            Thread.currentThread().interrupt();
            return;
        }
        System.out.println("---- Day summary ----");
        int totalRejected = 0;
        for (Counter c : counters) {
            System.out.println(
                c.getName() + ": " +
                c.getBills() + " bill(s), " +
                c.getRejected() + " rejected, Rs. " +
                c.getAmount()
            );
            totalRejected = totalRejected + c.getRejected();
        }
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
