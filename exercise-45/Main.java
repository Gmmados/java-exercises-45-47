public class Main {
    public static void main(String[] args) {
        Product[] products = {
            new Product("Notebook", 2.50),
            new Product("Pen", 1.25),
            new Product("Backpack", 24.99)
        };

        for (Product product : products) {
            product.display();
        }
    }
}

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.printf("%s: $%.2f%n", name, price);
    }
}
