public class Bike extends Vehicle {
    public final static String[] BIKE_NAMES = {"Yamaha", "Honda", "Suzuki", "KTM", "Royal Enfield"};

    public Bike(String name, String type, String vehicleNumber, String fuelType, int mileage, double baseRentalPrice) {
        super(name, type, vehicleNumber, fuelType, mileage, baseRentalPrice);
    }

    public static void validateName(String name) {
        boolean isValidName = false;
        for (String validName : BIKE_NAMES) {
            if (validName.equalsIgnoreCase(name)) {
                isValidName = true;
                break;
            }
        }
        if (!isValidName) {
            throw new IllegalArgumentException("Invalid bike name. Valid names are: " + String.join(", ", BIKE_NAMES));
        }
    }

    public static void validateType(String type) {
        if (!type.equalsIgnoreCase("Bike")) {
            throw new IllegalArgumentException("Invalid vehicle type for Bike. Expected 'Bike', but got: " + type);
        }
    }

    public static void validateFuelType(String fuelType) {
        if (!fuelType.equalsIgnoreCase("Petrol") && !fuelType.equalsIgnoreCase("Electric")) {
            throw new IllegalArgumentException(
                    "Invalid fuel type for Bike. Expected 'Petrol',or 'Electric', but got: "
                            + fuelType);
        }
    }
}