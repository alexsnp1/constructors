public class Circle {
    int radius;

    Circle(int radius) {
        this.radius = radius;
    }
    int getRadius() {
        return this.radius;
    }
    void setRadius(int newRadius) {
        this.radius = newRadius;
    }
    void calculateArea() {
        System.out.println("the area is " + Math.PI * radius * radius);
    }
    void calculateCircumference() {
        System.out.println("the Circumference is " + 2 * Math.PI * radius);
    }
}
