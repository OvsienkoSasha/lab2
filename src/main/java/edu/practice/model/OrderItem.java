package edu.practice.model;

import java.util.Locale;

public final class OrderItem {
    private static int nextId = 1;   // спільний лічильник номерів

    private final int id;            // незмінні дані
    private final String name;
    private final double price;
    private int quantity;            // змінюється лише через setQuantity

    // Конструктори доступні тільки в пакеті model: позиції створює Order
    OrderItem(String name, double price, int quantity) {
        this.id = nextId++;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Скорочений набір даних: кількість за замовчуванням 1
    OrderItem(String name, double price) {
        this(name, price, 1);
    }

    static boolean isValid(String name, double price, int quantity) {
        return name != null && !name.isBlank()
                && Double.isFinite(price) && price > 0
                && quantity > 0;
    }

    public boolean setQuantity(int quantity) {
        if (quantity <= 0) {
            return false;
        }
        this.quantity = quantity;
        return true;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    double cost() {
        return price * quantity;
    }

    public String info() {
        return String.format(Locale.US, "#%d %s %.2f x %d", id, name, price, quantity);
    }
}