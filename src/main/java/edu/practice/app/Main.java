package edu.practice.app;

import edu.practice.model.Order;
import edu.practice.model.OrderItem;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

public class Main {
    private static final PrintStream OUT =
            new PrintStream(System.out, true, StandardCharsets.UTF_8);

    public static void main(String[] args) {
        Order order = new Order();
        order.addItem("Клавіатура", 1200);
        order.addItem("Миша", 500, 2);
        print(order);

        List<OrderItem> copy = order.getItems();
        copy.clear();
        OUT.println("\nОчищено копію переліку ззовні:");
        print(order);

        OUT.println("\nПозиція з ціною -10: " + result(order.addItem("Кабель", -10)));
        OUT.println("Позиція без назви: " + result(order.addItem(" ", 50)));
        OUT.println("Кількість 0: " + result(order.addItem("Килимок", 100, 0)));

        OrderItem first = order.getItems().get(0);
        OUT.println("Нова кількість -5: " + result(first.setQuantity(-5)));
        OUT.println("Нова кількість 3: " + result(first.setQuantity(3)));
        print(order);

        order.removeItem(first.getId());
        OUT.println("\nВидалено позицію #" + first.getId() + ":");
        print(order);

        // Нижче рядки, які не компілюються (для звіту):
//         order.items.clear();
//         OrderItem item = new OrderItem("Кабель", -10, 1);
//         first.cost();
//         first.price = 1;
    }

    private static String result(boolean ok) {
        return ok ? "прийнято" : "відхилено";
    }

    private static void print(Order order) {
        OUT.println("Замовлення #" + order.getNumber());
        for (OrderItem item : order.getItems()) {
            OUT.println("+ " + item.info());
        }
        OUT.println(String.format(Locale.US, "Разом: %.2f", order.getTotal()));
    }
}