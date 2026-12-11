import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Storage {
    private static final ArrayList<Product> products = new ArrayList<>(); // Склад с товарами

    // CREATE
    public static void create(String name, String category, double price, int quantity) {
        Product p = new Product(name, category, price, quantity);
        products.add(p);
        System.out.println("* Товар добавлен на склад. Характеристики:");
        System.out.println("> ID: " + p.getID());
        System.out.println("> Имя: " + p.getName());
        System.out.println("> Категория: " + p.getCategory());
        System.out.println("> Цена: " + p.getPrice() + " руб.");
        System.out.println("> Количество: " + p.getQuantity());
    }

    // DELETE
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

    // ADD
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

    // REMOVE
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

    // INFO
    public static void info(Long ID) {
        for (Product p : products) {
            if (p.getID().equals(ID)) {
                System.out.println("* Характеристики товара:");
                System.out.println("> ID: " + p.getID());
                System.out.println("> Имя: " + p.getName());
                System.out.println("> Категория: " + p.getCategory());
                System.out.println("> Цена: " + p.getPrice() + " руб.");
                System.out.println("> Количество: " + p.getQuantity());
            } else {
                System.out.println("*! Товар с ID " + ID + " не найден.");
            }
        }
    }

    // TEST (для разработчиков: заполнить склад рандомными значениями)
    public static void test(int n) {
        if (n <= 0) {
            System.out.println("*! Введите число больше нуля!");
        } else  {
            System.out.println("* Создано " + n + " случайных товаров.");
            for (int i = 1; i <= n; i++) {
                Random rand = new Random();
                if (i % 2 == 0) {
                    String name = "Макароны";
                    String category = "Мучное";
                    double price = rand.nextDouble(100, 500);
                    int quantity = rand.nextInt(5, 50);
                    Product p = new Product(name, category, price, quantity);
                    products.add(p);
                }
                else {
                    String name = "Батончик";
                    String category = "Сладости";
                    double price = rand.nextDouble(50, 200);
                    int quantity = rand.nextInt(5, 50);
                    Product p = new Product(name, category, price, quantity);
                    products.add(p);
                }
            }
        }
    }

    // КАТЕГОРИЯ КОМАНД LIST:
    // FULL
    public static void listFull() {
        if (products.isEmpty()) {
            System.out.println("* Склад пуст.");
        } else {
            System.out.println("* Все товары на складе:");
            for (Product p : products) {
                System.out.println("> " + p.getID() + " " + p.getName() + ", " + p.getCategory() + ", " + p.getPrice() + " руб., " + p.getQuantity() + " шт.");
            }
        }
    }

    // CATEGORY
    public static void listCategory(String category) {
        if (products.isEmpty()) {
            System.out.println("* Склад пуст.");
        } else {
            System.out.println("* Все товары на складе категории " + category + ":");
            for (Product p : products) {
                if (p.getCategory().equals(category)) {
                    System.out.println("> " + p.getID() + " " + p.getName() + ", " + p.getPrice() + " руб., " + p.getQuantity() + " шт.");
                }
            }
        }
    }
}
