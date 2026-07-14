package merchandise;
public abstract class Vehicle {
    //Initializing Variables
    private String make;
    private String model;

    //Constructor
    public Vehicle(String make, String model) {
        this.make = make;
        this.model = model;
    }

    //Methods for retrieving make & model
    public String getMake(){
        return make;
    }
    public String getModel(){
        return model;
    }

    //Methods for setting make and model after object creation
    public void setMake(String newMake) {
        make = newMake;
    }
    public void setModel(String newModel) {
        model = newModel;
    }

    //Abstract method for getting the details (expanded in other classes)
    public abstract String getDetails();
}


