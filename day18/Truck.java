public class Truck extends Vehicle {
    public final static String[] TRUCK_NAMES = {"Volvo", "Scania", "Tata", "MAN"};

    public Truck(String name, String type, String vehicleNumber, String fuelType, int mileage, double baseRentalPrice) {
        super(name, type, vehicleNumber, fuelType, mileage, baseRentalPrice);
    }

    public static void validateName(String name) {
        boolean isValidName = false;
        for (String validName : TRUCK_NAMES) {
            if (validName.equalsIgnoreCase(name)) {
                isValidName = true;
                break;
            }
        }
        if (!isValidName) {
            throw new IllegalArgumentException("Invalid truck name. Valid names are: " + String.join(", ", TRUCK_NAMES));
        }
    }
    public static void validateType(String type) {
        if (!type.equalsIgnoreCase("Truck")) {
            throw new IllegalArgumentException("Invalid vehicle type for Truck. Expected 'Truck', but got: " + type);
        }
    }
    public static void validateFuelType(String fuelType) {
        if (!fuelType.equalsIgnoreCase("Diesel")) {
            throw new IllegalArgumentException("Invalid fuel type for Truck. Expected 'Diesel', but got: " + fuelType);
        }
    }

}
