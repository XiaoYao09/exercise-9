package main;

public class GravelCar extends RallyCar {
    private double suspensionTravel;

    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    public double getSuspensionTravel() {
        return suspensionTravel;
    }

    public void setSuspensionTravel(double suspensionTravel) {
        this.suspensionTravel = suspensionTravel;
    }

    @Override
    public double calculatePerformance() {
        return getHorsepower()+ suspensionTravel * 1.74;
    }
}