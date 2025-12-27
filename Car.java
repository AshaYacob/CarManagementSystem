public class Car {

    private String brand;
    private String model;
    private int year;
    private String plateNumber;

    public Car(String brand, String model, int year, String plateNumber) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.plateNumber = plateNumber;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getPlateNumber() {
        return plateNumber;
    }
}
