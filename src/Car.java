public class Car {

    String brand;

    public Car(String brand) {
        this.brand = brand;
    }

    public Car() {
        brand = "BMW";
    }

    @Override
    public String toString() {
        return brand;
    }
}
