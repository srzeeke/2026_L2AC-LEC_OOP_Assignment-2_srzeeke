class Frigate extends SeaVessel {
    Frigate(String name, int maxPassengers, double maxSpeed, double displacement) {
        super(name, maxPassengers, maxSpeed, displacement);
    }

    @Override
    public void launch() {
        System.out.println(name + " has launched at sea.");
    }

    void fireGun() {
        System.out.println(name + " fires its guns!");
    }
}