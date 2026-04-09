class PoliceCar implements IsLandVehicle, IsEmergency {
    String name;
    int maxPassengers;
    double maxSpeed;
    int numWheels;
    String badgeNumber;

    PoliceCar(String name, int maxPassengers, double maxSpeed, String badgeNumber) {
        this.name = name;
        this.maxPassengers = maxPassengers;
        this.maxSpeed = maxSpeed;
        this.numWheels = 4;
        this.badgeNumber = badgeNumber;
    }

    @Override
    public void drive() {
        System.out.println(name + " (badge " + badgeNumber + ") is patrolling.");
    }

    @Override
    public int getNumWheels() {
        return numWheels;
    }

    @Override
    public void soundSiren() {
        System.out.println(name + " sounds its SIREN: WEE-WOO WEE-WOO!");
    }
}