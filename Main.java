public class Main {
    public static void main(String[] args) {
        Object[] myArray = {
            new Jeep("Wrangler", 5, 180),
            new Hovercraft("AirGlider", 10, 120),
            new Frigate("HMS Defender", 200, 55, 8500),
            new PoliceCar("Police Unit 7", 4, 220, "BADGE-007")
        };

        for (Object v : myArray) {
            System.out.println("--- " + v.getClass().getSimpleName() + " ---");
            if (v instanceof IsLandVehicle) ((IsLandVehicle) v).drive();
            if (v instanceof IsEmergency)   ((IsEmergency)   v).soundSiren();
            if (v instanceof Jeep)          ((Jeep)          v).soundHorn();
            if (v instanceof Hovercraft)    ((Hovercraft)    v).enterSea();
            if (v instanceof Frigate)       ((Frigate)       v).fireGun();
        }
    }
}