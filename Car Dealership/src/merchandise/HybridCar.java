package merchandise;

public class HybridCar extends Car{
    //Initializing Unique Variables
    private int tankCapacity; //gal
    private double batteryCapacity; //kWh
    private int octaneRating;

    public HybridCar(String make, String model, int tankCapacity,
                     int batteryCapacity, int octaneRating) {
        super(make, model);
        this.tankCapacity = tankCapacity;
        this.batteryCapacity = batteryCapacity;
        this.octaneRating = octaneRating;
    }

    //Getters & Setters
    public int getTankCapacity() {
        return tankCapacity;
    }
    public void setTankCapacity(int tankCapacity) {
        this.tankCapacity = tankCapacity;
    }
    public double getBatteryCapacity() {
        return batteryCapacity;
    }
    public void setBatteryCapacity(double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }
    public int getOctaneRating() {
        return octaneRating;
    }
    public void setOctaneRating(int octaneRating) {
        this.octaneRating = octaneRating;
    }

    @Override
    public String toString() {
        return "HybridCar{" +
                "make='" + getMake() + "'" + '\'' +
                ", model='" + getModel() + '\'' +
                ", tankCapacity='" + getTankCapacity() + '\'' +
                ", batteryCapacity='" + getBatteryCapacity() + '\'' +
                ", octaneRating='" + getOctaneRating() + '\'' +
                '}';
    }
}


