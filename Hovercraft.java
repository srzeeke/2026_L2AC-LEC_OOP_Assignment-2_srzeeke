class Hovercraft extends LandVehicle {
    Hovercraft(String name, int maxPassengers, double maxSpeed) {
        super(name, maxPassengers, maxSpeed, 0);
    }

    @Override
    public void drive() {
        System.out.println(name + " is hovering over land.");
    }

    void enterLand() {
        System.out.println(name + " entering land mode.");
    }

    void enterSea() {
        System.out.println(name + " entering sea mode.");
    }
}