public class BusinessCar extends Car {

    public BusinessCar(String brand, String model, int year, int mileage) {
        super(brand, model, year, mileage);
    }

    @Override
    public double calculateRent(int time, double mass) {
        return time * 0.15;
    }
}
