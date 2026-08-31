public class Car extends Vehicle {
    public final static String[] CAR_NAMES = {"Toyota", "Honda", "Ford", "BMW", "Audi"};

    public Car(String name, String type, String vehicleNumber, String fuelType, int mileage, double baseRentalPrice) {
        super(name, type, vehicleNumber, fuelType, mileage, baseRentalPrice);
    }

    public static void validateName(String name) {
        boolean isValidName = false;
        for (String validName : CAR_NAMES) {
            if (validName.equalsIgnoreCase(name)) {
                isValidName = true;
                break;
            }
        }
        if (!isValidName) {
            throw new IllegalArgumentException("Invalid car name. Valid names are: " + String.join(", ", CAR_NAMES));
        }
    }

    public static void validateType(String type) {
        if (!type.equalsIgnoreCase("Car")) {
            throw new IllegalArgumentException("Invalid vehicle type for Car. Expected 'Car', but got: " + type);
        }
    }

    public static void validateFuelType(String fuelType) {
        if (!fuelType.equalsIgnoreCase("Petrol") && !fuelType.equalsIgnoreCase("Diesel")
                && !fuelType.equalsIgnoreCase("Electric") && !fuelType.equalsIgnoreCase("Hybrid")) {
            throw new IllegalArgumentException(
                    "Invalid fuel type for Car. Expected 'Petrol', 'Diesel', 'Electric', or 'Hybrid', but got: "
                            + fuelType);
        }
    }
}