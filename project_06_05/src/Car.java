public abstract class Car {
    protected String brand;
    protected String model;
    protected int year;
    protected int mileage;

    public Car(String brand, String model, int year, int mileage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
    }

    public int getMileage() {
        return mileage;
    }

    public abstract double calculateRent(int time, double mass);

    @Override
    public String toString() {
        return brand + " " + model +
                " | " + year +
                " | pārskriens: " + mileage;
    }
}