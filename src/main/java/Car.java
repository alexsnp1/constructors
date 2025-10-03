public class Car {
    String brand;
    int year;

    Car(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }
    String getBrand() {
        return this.brand;
    }
    int getYear() {
        return this.year;
    }
    void setBrand(String newBrand) {
        this.brand = newBrand;
    }
    void setYear(int newYear) {
        this.year = newYear;
    }
    void print() {
        System.out.println("The brand of this car is " +
                this.brand + " the year of this car is " + this.year);

    }
}
