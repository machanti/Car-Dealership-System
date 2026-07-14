package merchandise;
public class DieselTruck extends Truck{
    //Initializing Unique Variables
    private int cetaneRating;

    //Constructor
    public DieselTruck(String make, String model, int tankCapacity, int cetaneRating) {
        super(make, model, tankCapacity);
        this.cetaneRating = cetaneRating;
    }

    //Getter & Setter
    public int getCetaneRating() {
        return cetaneRating;
    }
    public void setCetaneRating(int cetaneRating) {
        this.cetaneRating = cetaneRating;
    }

    //toString for getDetails
    @Override
    public String toString() {
        return "DieselTruck{" +
                "make='" + getMake() + '\'' +
                ", model='" + getModel() + '\'' +
                ", tankCapacity='" + getTankCapacity() + " gal" + '\'' +
                ", cetaneRating='" + getCetaneRating() + '\''
                + '}';
    }

    @Override
    public String getDetails() {
        return toString();
    }
}


