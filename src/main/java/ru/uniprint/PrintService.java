package ru.uniprint;

import java.util.ArrayList;
import java.util.List;

public class PrintService {
    public static List<String> history = new ArrayList<>();

    public String submit(
            String type,
            int pages,
            String customer,
            boolean urgent,
            boolean delivery) {
        if (pages < 1 || pages > 500) {
            throw new IllegalArgumentException("Число страниц должно быть от 1 до 500");
        }
        if (!"BW".equals(type) && !"COLOR".equals(type)) {
            throw new IllegalArgumentException("Неизвестный тип печати: " + type);
        }
        if (!"STAFF".equals(customer) && !"STUDENT".equals(customer)) {
            throw new IllegalArgumentException("Неизвестная категория: " + customer);
        }

        double total = 0;

        if (type.equals("BW")) {
            total = pages * 5;
            if (customer.equals("STUDENT")) {
                total = total - total * 0.1;
            }
            if (urgent) {
                total += 100;
            }
            if (delivery) {
                total += 200;
            }
        } else {
            total = pages * 15;
            if (urgent) {
                total += 100;
            }
            if (customer.equals("STUDENT")) {
                total = total - total * 0.1;
            }
            if (delivery) {
                total += 200;
            }
        }

        String order = type + ";" + pages
                + ";" + customer + ";" + total;
        history.add(order);

        System.out.println("Order created");
        System.out.println("Price: " + total);

        return "OK:" + total;
    }

    public void printReport() {
        for (String order : history) {
            System.out.println(order);
        }
    }

    public void clearHistory() {
        history.clear();
    }
}
