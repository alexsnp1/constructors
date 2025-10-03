public class Rectangle {
    int width;
    int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }
    int getWidth() {
        return this.width;
    }
    int getHeight() {
        return this.height;
    }
    void setWidth(int newWidth) {
        this.width = newWidth;
    }
    void calculateArea () {
        System.out.println("The square of this rectangle is " + width * height);
    }
}
