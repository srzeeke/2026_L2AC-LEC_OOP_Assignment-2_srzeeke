abstract class LandVehicle extends Vehicle {
    int numWheels;

    LandVehicle(String name, int maxPassengers, double maxSpeed, int numWheels) {
        super(name, maxPassengers, maxSpeed);
        this.numWheels = numWheels;
    }

    abstract void drive();
}