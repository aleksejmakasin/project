public class Van extends Car {

    private double maxMass;

    public Van(String brand, String model, int year,
               int mileage, double maxMass) {
        super(brand, model, year, mileage);
        this.maxMass = maxMass;
    }

    public double getMaxMass() {
        return maxMass;
    }

    @Override
    public double calculateRent(int time, double mass) {
        return time * 0.05 + 0.1 * mass;
    }

    @Override
    public String toString() {
        return super.toString() +
                " |max krava: " + maxMass + " kg";
    }
}