import java.util.ArrayList;
import java.util.Objects;

public class Storage {
    private static final ArrayList<Product> products = new ArrayList<>(); // Склад с товарами

    // Добавить товар на склад.
    public static void create(String name, String category, double price, int quantity) {
        Product product = new Product(name, category, price, quantity);
        products.add(product);
        System.out.println("* Товар добавлен на склад. Характеристики:");
        System.out.println("> ID: " + product.getID());
        System.out.println("> Имя: " + name);
        System.out.println("> Категория: " + category);
        System.out.println("> Цена: " + price + " руб.");
        System.out.println("> Количество: " + quantity);
    }

    // Удалить товар со склада.
    public static void delete(Long ID) {
        for (Product p : products) {
            if (Objects.equals(p.getID(), ID)) {
                System.out.println("* Товар с ID " + ID + " и именем " + p.getName() + " удалён со склада.");
                products.remove(p);
            } else {
                System.out.println("*! Товар с ID " + ID + " не найден.");
            }
        }
    }

    // Пополнить выбранную позицию.
    public static void add(Long ID, int quantity) {
        for (Product p : products) {
            if (p.getID().equals(ID)) {
                int newQuantity = p.getQuantity() + quantity;
                System.out.println("* Товар " + p.getName() + " (" + p.getQuantity() + " штук) пополнен на " + quantity + " штук.");
                System.out.println("* Текущее количество: " + newQuantity + " штук.");
                p.setQuantity(newQuantity);
            } else {
                System.out.println("*! Товар с ID " + ID + " не найден.");
            }
        }
    }

    // Убрать товары из позиции.
    public static void remove(Long ID, int quantity) {
        for (Product p : products) {
            if (p.getID().equals(ID)) {
                int newQuantity = p.getQuantity() - quantity;
                if (newQuantity >= 0) {
                    System.out.println("* Товар " + p.getName() + " (" + p.getQuantity() + " штук) убран на " + quantity + " штук.");
                    System.out.println("* Текущее количество: " + newQuantity + " штук.");
                    p.setQuantity(newQuantity);
                } else {
                    System.out.println("*! Недостаточно товаров на складе.");
                    System.out.println("* Текущее количество: " + p.getQuantity() + " штук.");
                }
            } else {
                System.out.println("*! Товар с ID " + ID + " не найден.");
            }
        }
    }
}
