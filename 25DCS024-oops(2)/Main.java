package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        DaySales sales = new DaySales();

        Counter[] counters = {
            new DineInCounter(
                new String[]{"Pizza", "Soup", "Sushi", "Pasta"},
                sales
            ),

            new OnlineCounter(
                new String[]{"Soup", "Pasta", "Burger", "Pizza"},
                sales
            )
        };

        Thread[] threads = new Thread[2];

        for (int i = 0; i < counters.length; i++) {

            threads[i] = new Thread(
                counters[i], counters[i].getName()
            );

            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {
            threads[i].join();
        }

        System.out.println("---- Day summary ----");

        int totalRejected = 0;

        for (Counter c : counters) {

            System.out.println(
                c.getName() + ": " + c.getBills()
                + " bill(s), " + c.getRejected()
                + " rejected, Rs. " + c.getAmount()
            );

            totalRejected += c.getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
 
             