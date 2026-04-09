abstract class SeaVessel extends Vehicle {
    double displacement;

    SeaVessel(String name, int maxPassengers, double maxSpeed, double displacement) {
        super(name, maxPassengers, maxSpeed);
        this.displacement = displacement;
    }

    abstract void launch();
}