package merchandise;

public class ElectricCar extends Car {
    //Initializing Unique Variable
    private double batteryCapacity; //kWh

    //Constructor
    public ElectricCar(String make, String model, double batteryCapacity) {
        super(make, model);
        this.batteryCapacity = batteryCapacity;
    }

    //Getter & Setter for batteryCapacity var
    public double getBatteryCapacity() {
        return batteryCapacity;
    }
    public void setBatteryCapacity(double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    //toString for getDetails
    @Override
    public String toString() {
        return "ElectricCar{" +
                "make='" + getMake() + '\'' +
                ", model='" + getModel() + '\'' +
                ", batteryCapacity='" + getBatteryCapacity() +
                " kWh" + '\'' + '}';
    }

    @Override
    public String getDetails() {
        return toString();
    }

}


