public class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    String getName() {
        return this.name;
    }
    double getPrice() {
        return this.price;
    }
    void setPrice(double newPrice) {
        this.price = newPrice;
    }

    void applyDiscount(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            System.out.println("Скидка должна быть от 0 до 100%");
            return;
        }
        this.price = this.price - (this.price * discountPercent / 100);
    }
    void printInfo() {
        System.out.println("The product is " + this.name + " and the price is " + this.price);
    }
}
