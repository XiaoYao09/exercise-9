package main;
public class AsphaltCar extends RallyCar {
    private double downforce;

    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }

    public double getDownforce() {
        return downforce;
    }

    public void setDownforce(double downforce) {
        this.downforce = downforce;
    }

    @Override
    public double calculatePerformance() {
        return getHorsepower() * 1.2 + downforce * 3.2;
    }
}