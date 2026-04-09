class Jeep extends LandVehicle {
    Jeep(String name, int maxPassengers, double maxSpeed) {
        super(name, maxPassengers, maxSpeed, 4);
    }

    @Override
    public void drive() {
        System.out.println(name + " is driving on land.");
    }

    void soundHorn() {
        System.out.println(name + " goes BEEP!");
    }
}