public class Product {
    private final Long ID; // ID
    private String name; // Имя
    private String category; // Категория
    private double price; // Цена
    private int quantity; // Количество

    private static Long genID = 1L; // Счётчик для создания уникального идентификатора

    public Product(String name, String category, double price, int quantity) {
        this.ID = genID++; // Присваивание уникального идентификатора
        this.name = name;
        this.category = category;
        this.price = Math.round(price * 100.0) / 100.0;
        this.quantity = quantity;
    }

    // Геттеры и сеттеры

    public Long getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = Math.round(price * 100.0) / 100.0;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
