package merchandise;


public class Truck extends Vehicle{
    //Initializing Unique Variable
    private int tankCapacity; // gal

    //Constructor
    public Truck(String make, String model, int tankCapacity) {
        super(make, model);
        this.tankCapacity = tankCapacity;
    }

    //Getter & Setter
    public int getTankCapacity() {
        return tankCapacity;
    }
    public void setTankCapacity(int tankCapacity) {
        this.tankCapacity = tankCapacity;
    }

    //toString for getDetails
    @Override
    public String toString() {
        return "Truck{" +
                "make='" + getMake() + '\'' +
                ", model='" + getModel() + '\'' +
                ", tankCapacity='" + getTankCapacity() + " gal" + '\'' +
                '}';
    }

    @Override
    public String getDetails() {
        return toString();
    }
}


