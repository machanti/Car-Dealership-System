package merchandise;

public class GasTruck extends Truck{
    //Initializing Unique Variables
    private int octaneRating;

    //Constructor
    public GasTruck(String make, String model, int tankCapacity, int octaneRating) {
        super(make, model, tankCapacity);
        this.octaneRating = octaneRating;
    }

    //Getter & Setter
    public int getOctaneRating() {
        return octaneRating;
    }
    public void setOctaneRating(int octaneRating) {
        this.octaneRating = octaneRating;
    }

    //toString for getDetails
    @Override
    public String toString() {
        return "GasTruck{" +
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


