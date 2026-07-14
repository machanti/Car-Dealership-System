package merchandise;

public class Car extends Vehicle {
    public Car(String make, String model) {
        super(make, model);
    }


    //toString for getDetails
    @Override
    public String toString() {
        return "Car{" +
                "make='" + getMake() + '\'' +
                ", model='" + getModel() + '\'' +
                '}';
    }

    //Returns make & model
    @Override
    public String getDetails() {
        return toString();
    }
}

