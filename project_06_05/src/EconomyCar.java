public class EconomyCar extends Car {

    public EconomyCar(String brand, String model, int year, int mileage) {
        super(brand, model, year, mileage);
    }

    @Override
    public double calculateRent(int time, double mass) {
        return time * 0.05;
    }
}