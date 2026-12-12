package edu.practice.model;

import java.util.ArrayList;
import java.util.List;

public final class Order {
    private static int nextNumber = 1;

    private final int number;
    private final List<OrderItem> items = new ArrayList<>();

    public Order() {
        this.number = nextNumber++;
    }

    public boolean addItem(String name, double price, int quantity) {
        if (!OrderItem.isValid(name, price, quantity)) {
            return false;
        }
        items.add(new OrderItem(name, price, quantity));
        return true;
    }

    public boolean addItem(String name, double price) {
        if (!OrderItem.isValid(name, price, 1)) {
            return false;
        }
        items.add(new OrderItem(name, price));
        return true;
    }

    public boolean removeItem(int id) {
        return items.removeIf(item -> item.getId() == id);
    }

    // Повертається копія: зміни в ній не впливають на замовлення
    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    // Сума не зберігається, а щоразу обчислюється за позиціями
    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.cost();
        }
        return total;
    }

    public int getNumber() { return number; }
}