package merchandise;
public class GasolineCar extends Car {
    //Initializing Unique Variables
    private int tankCapacity; //gal
    private int octaneRating;

    //Constructor
    public GasolineCar(String make, String model, int tankCapacity, int octaneRating) {
        super(make, model);
        this.tankCapacity = tankCapacity;
        this.octaneRating = octaneRating;
    }

    //Getters & Setters
    public int getTankCapacity() {
        return tankCapacity;
    }
    public void setTankCapacity(int tankCapacity) {
        this.tankCapacity = tankCapacity;
    }
    public int getOctaneRating() {
        return octaneRating;
    }
    public void setOctaneRating(int octaneRating) {
        this.octaneRating = octaneRating;
    }

    //toString for getDetails
    @Override
    public String toString() {
        return "GasolineCar{" +
                "make='" + getMake() + '\'' +
                ", model='" + getModel() + '\'' +
                ", tankCapacity='" + getTankCapacity() + " gal" + '\'' +
                ", octaneRating='" + getOctaneRating() + '\''
                + '}';
    }

    @Override
    public String getDetails() {
        return toString();
    }
}


