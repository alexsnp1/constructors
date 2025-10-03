public class Main {
    public static void main(String[] args) {

        Car car1 = new Car("Toyota", 2020);
        car1.setYear(2025);
        car1.print();

        Rectangle rectangle1 = new Rectangle(5,10);
        rectangle1.setWidth(10);
        rectangle1.calculateArea();

        Book book1 = new Book("DAY Z", "Some Author");
        book1.setAuthor("Good Author");
        book1.printInfo();

        BankAccount bankAccount = new BankAccount("Alex", 10000);
        bankAccount.deposit(500);
        bankAccount.withdraw(1000);
        bankAccount.printBalance();

        Point point = new Point(1.3, 5.2);
        point.setX(3.1);
        point.print();

        StudentGroup studentGroup = new StudentGroup("Winners", 15);
        studentGroup.setStudentCount(10);
        studentGroup.printInfo();

        Circle circle = new Circle(3);
        circle.setRadius(5);
        circle.calculateArea();
        circle.calculateCircumference();

        Teacher teacher = new Teacher("Brandon", "Biology");
        teacher.setSubject("Maths");
        teacher.printInfo();

        Product product = new Product("water", 5);
        product.setPrice(10);
        product.applyDiscount(20);
        product.printInfo();

        Laptop laptop = new Laptop("Sony", 1400);
        laptop.setPrice(1200);
        laptop.printInfo();




    }

}
