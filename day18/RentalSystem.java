public class RentalSystem {
    private Vehicle[] vehicles;
    private static final double INITIAL_DEPOSIT = 100;

    public RentalSystem() {
        this.vehicles = new Vehicle[10];
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null.");
        }

        for (int i = 0; i < vehicles.length; i++) {

            if (vehicles[i] != null && vehicles[i].getVehicleNumber().equalsIgnoreCase(vehicle.getVehicleNumber())) {
                throw new IllegalArgumentException(
                        "Vehicle with number " + vehicle.getVehicleNumber() + " already exists.");
            }

            if (vehicles[i] == null) {
                vehicles[i] = vehicle;
                return;
            }
        }
        System.out.println("Vehicle list is full. Cannot add more vehicles.");
    }

    public void displayVehicles() {
        System.out.println("-------Vehicle Details-------");
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null) {
                vehicle.getDetails();
                System.out.println("--------------------");
            }
        }
    }

    public Vehicle getVehicleByNumber(String vehicleNumber) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null && vehicle.getVehicleNumber().equalsIgnoreCase(vehicleNumber)) {
                return vehicle;
            }
        }
        return null; 
    }

    public void rentVehicle(String vehicleNumber,RentalSystem rentalSystem,int days, String userId, int pin, UserSystem userSystem, BankCustomer bankCustomer, int bankPin) {
        if (vehicleNumber == null || vehicleNumber.isEmpty()) {
            throw new IllegalArgumentException("Vehicle number cannot be null or empty.");
        }
        if (days <= 0) {
            throw new IllegalArgumentException("Rental days must be greater than zero.");
        }

        if(userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty.");
        }

        if(pin < 1000 || pin > 9999) {
            throw new IllegalArgumentException("Invalid PIN. Please enter a 4-digit PIN.");
        }

        if(bankCustomer == null) {
            throw new IllegalArgumentException("Bank customer cannot be null.");
        }

        if (userSystem == null) {
            throw new IllegalArgumentException("User system cannot be null.");
        }
        
        if(rentalSystem == null) {
            throw new IllegalArgumentException("Rental system cannot be null.");
        }
        
        //if vehicleNumber is not found in the vehicles array, print "Vehicle with number <vehicleNumber> not found."
        
        if(rentalSystem.getVehicleByNumber(vehicleNumber) == null) {
            throw new IllegalArgumentException("Vehicle with number " + vehicleNumber + " not found.");
        }

    
        User user = userSystem.getUserById(userId);

        for (Vehicle vehicle : vehicles) {
            if (vehicle != null && vehicle.getVehicleNumber().equalsIgnoreCase(vehicleNumber)) {

                if (user == null) {
                    throw new IllegalArgumentException("User cannot be null.");
                }

                System.out.println("YOU HAVE SELECTED THE VEHICLE: " + vehicle.getName() + " (" + vehicle.getType() + ") with Vehicle Number: " + vehicle.getVehicleNumber() + " for " + days + " days." + " base rental price: $" + vehicle.getBaseRentalPrice());

                double rentalCost = vehicle.calculateRentalCost(days, vehicle.getName());
                user.addTotalAmountDue(rentalCost);
                System.out.println("Welcome, " + user.getName() + "!");

                if(user.getTotalAmountDue() <= 0) {
                    throw new IllegalArgumentException("You have no outstanding dues.");
                }
                user.addPayment(userId, pin, INITIAL_DEPOSIT, bankCustomer, bankPin);
                System.out.println("Initial deposit of $" + INITIAL_DEPOSIT + " has been made successfully.");

                

                System.out.println("Vehicle rented successfully. Total cost: " + rentalCost);
                return;
            }
        }
        System.out.println("Vehicle with number " + vehicleNumber + " not found.");
    }

}
