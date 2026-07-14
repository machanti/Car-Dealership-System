package merchandise;


public class Main {
     static void main(String[] args) {

        //Demonstration Inventory
        Vehicle[] inventory = {
                new Car("Honda", "Civic"),
                new ElectricCar("Tesla", "Model Y", 75),
                new GasolineCar("Subaru", "Outback", 18, 87),
                new HybridCar("Toyota", "Prius", 11, 60, 87),
                new Truck("Ram", "2500", 13),
                new GasTruck("Ford", "F-150", 20, 87),
                new DieselTruck("Ram", "2500",25, 50)
        };

        //Prints out different objects using getDetails
        for (Vehicle vehicle : inventory) {
            System.out.println(vehicle.getDetails());
        }
    }
}

