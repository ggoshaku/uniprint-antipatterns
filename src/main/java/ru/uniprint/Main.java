package ru.uniprint;

public class Main {
    public static void main(String[] args) {
        PrintService service = new PrintService();
        System.out.println(service.submit("BW", 10, "STAFF", false, false));
        System.out.println(service.submit("COLOR", 10, "STAFF", false, true));
        System.out.println("Report:");
        for (PrintOrder order : service.history()) {
            System.out.printf("%s;%d;%s;%s;%s;%s%n", order.type(), order.pages(),
                    order.customer(), order.urgent(), order.delivery(), order.total());
        }
    }
}
