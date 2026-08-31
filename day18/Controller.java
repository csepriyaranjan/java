import java.util.Scanner;

public class Controller {

    // NOTES - del /s /q *.class

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        UserSystem userSystem = new UserSystem();
        RentalSystem rentalSystem = new RentalSystem();
        bank.addCustomer(new BankCustomer("C001", "John Doe", 1000.0, 1234));
        bank.addCustomer(new BankCustomer("C002", "Jane Smith", 500.0, 5678));
        bank.addCustomer(new BankCustomer("C003", "Alice Johnson", 2000.0, 9012));

        rentalSystem.addVehicle(new Car("Toyota", "car", "CAR001", "Petrol", 150, 1000));
        rentalSystem.addVehicle(new Bike("Yamaha", "bike", "BIKE001", "Petrol", 100, 500));
        rentalSystem.addVehicle(new Truck("Volvo", "truck", "TRUCK001", "Diesel", 200, 2000));

        userSystem.addUser(new User("Alice", "1234567890", "U001", 1111));
        userSystem.addUser(new User("Bob", "0987654321", "U002", 2222));

        while (true) {
            System.out.println("------ System -----");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.print("Enter choice : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:

                    System.out.println("------ Admin -----");
                    System.out.print("Enter Admin PIN: ");
                    int adminPin = sc.nextInt();
                    if (adminPin != 1234) {
                        System.out.println("Invalid Admin PIN. Access denied.");
                        break;
                    }
                    // Admin functionality
                    while (true) {
                        System.out.println("------ Admin -----");
                        System.out.println("1. Add Vehicle");
                        System.out.println("2. Display Vehicles");
                        System.out.println("3. Add User");
                        System.out.println("4. Display Users");
                        System.out.println("5. Display Total Revenue");
                        System.out.println("6. Back to Main Menu");
                        System.out.print("Enter choice : ");
                        int adminChoice = sc.nextInt();

                        if (adminChoice == 6) {
                            break; // Exit to main menu
                        }
                        switch (adminChoice) {
                            case 1:
                                // Add Vehicle
                                System.out.println("------ Add Vehicle -----");
                                System.out.println("Select Vehicle Type:");
                                System.out.println("1. Car");
                                System.out.println("2. Bike");
                                System.out.println("3. Truck");
                                System.out.println("4. Back to Main Menu");
                                System.out.print("Enter choice : ");
                                int vehicleTypeChoice = sc.nextInt();

                                if (vehicleTypeChoice == 4) {
                                    break; // Exit to main menu
                                }

                                switch (vehicleTypeChoice) {
                                    case 1:
                                        // Add Car
                                        System.out.print("Enter Car Name: ");
                                        String carName = sc.next();
                                        System.out.print("Enter Car Vehicle Number: ");
                                        String carVehicleNumber = sc.next();
                                        System.out.print("Enter Car Fuel Type: ");
                                        String carFuelType = sc.next();
                                        System.out.print("Enter Car Mileage: ");
                                        int carMileage = sc.nextInt();
                                        System.out.print("Enter Car Base Rental Price: ");
                                        double carBaseRentalPrice = sc.nextDouble();
                                        rentalSystem.addVehicle(new Car(carName, "car", carVehicleNumber, carFuelType,
                                                carMileage, carBaseRentalPrice));
                                        break;
                                    case 2:
                                        // Add Bike
                                        System.out.print("Enter Bike Name: ");
                                        String bikeName = sc.next();
                                        System.out.print("Enter Bike Vehicle Number: ");
                                        String bikeVehicleNumber = sc.next();
                                        System.out.print("Enter Bike Fuel Type: ");
                                        String bikeFuelType = sc.next();
                                        System.out.print("Enter Bike Mileage: ");
                                        int bikeMileage = sc.nextInt();
                                        System.out.print("Enter Bike Base Rental Price: ");
                                        double bikeBaseRentalPrice = sc.nextDouble();
                                        rentalSystem
                                                .addVehicle(new Bike(bikeName, "bike", bikeVehicleNumber, bikeFuelType,
                                                        bikeMileage, bikeBaseRentalPrice));
                                        break;
                                    case 3:
                                        // Add Truck
                                        System.out.print("Enter Truck Name: ");
                                        String truckName = sc.next();
                                        System.out.print("Enter Truck Vehicle Number: ");
                                        String truckVehicleNumber = sc.next();
                                        System.out.print("Enter Truck Fuel Type: ");
                                        String truckFuelType = sc.next();
                                        System.out.print("Enter Truck Mileage: ");
                                        int truckMileage = sc.nextInt();
                                        System.out.print("Enter Truck Base Rental Price: ");
                                        double truckBaseRentalPrice = sc.nextDouble();
                                        rentalSystem.addVehicle(new Truck(truckName, "truck", truckVehicleNumber,
                                                truckFuelType, truckMileage, truckBaseRentalPrice));
                                        break;
                                    case 4:
                                        System.out.println("Returning to Main Menu...");
                                        // Back to Main Menu
                                        break;
                                    default:
                                        System.out.println("Invalid choice. Please try again.");
                                }

                                break;
                            case 2:
                                // Display Vehicles
                                rentalSystem.displayVehicles();
                                break;
                            case 3:
                                // Add User
                                System.out.print("Enter User Name: ");
                                String userName = sc.next();
                                System.out.print("Enter Phone Number: ");
                                String phoneNumber = sc.next();
                                System.out.print("Enter User ID: ");
                                String userId = sc.next();
                                System.out.print("Enter PIN: ");
                                int pin = sc.nextInt();
                                User user = new User(userName, phoneNumber, userId, pin);
                                userSystem.addUser(user);
                                break;
                            case 4:
                                // Display Users
                                System.out.println("-------User Details-------");
                                for (User u : userSystem.getUsers()) {
                                    if (u != null) {
                                        System.out.println("User ID: " + u.getUserId());
                                        System.out.println("Name: " + u.getName());
                                        System.out.println("Phone Number: " + u.getPhoneNumber());
                                        System.out.println("Total Amount Paid: $" + u.getTotalAmountPaid());
                                        System.out.println("Total Amount Due: $" + u.getTotalAmountDue());
                                        System.out.println("--------------------");
                                    }
                                }
                                break;
                            case 5:
                                // Display Total Revenue
                                double totalRevenue = userSystem.getTotalEarning();
                                System.out.println("Total Revenue: $" + totalRevenue);
                                break;
                           
                            case 6:
                                System.out.println("Returning to Main Menu...");
                                // Back to Main Menu
                                break;
                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    }
                
                    break;
                case 2:
                    // User functionality

                    while (true) {
                        System.out.println("------ User -----");
                        System.out.println("1. Rent Vehicle");
                        System.out.println("2. Make Payment");
                        System.out.println("3. Display Total Due");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter choice : ");
                        int userChoice = sc.nextInt();

                        if (userChoice == 4) {
                            break; // Exit to main menu
                        }
                        switch (userChoice) {
                            case 1:
                                // Rent Vehicle

                                rentalSystem.displayVehicles();
                                System.out.println("------ Rent Vehicle -----");
                                System.out.print("Enter Vehicle Number: ");
                                String vehicleNumber = sc.next();
                                System.out.print("Enter Rental Days: ");
                                int days = sc.nextInt();
                                System.out.print("Enter User ID: ");
                                String userId = sc.next();
                                System.out.print("Enter PIN: ");
                                int pin = sc.nextInt();

                                System.out.print("For initial deposit of $100, please provide your bank details.\n");
                                System.out.print("Enter Bank Customer ID: ");
                                String bankCustomerId = sc.next();
                                System.out.print("Enter Bank PIN: ");
                                int bankPin = sc.nextInt();
                                rentalSystem.rentVehicle(vehicleNumber,rentalSystem, days, userId, pin, userSystem,
                                        bank.getCustomerById(bankCustomerId), bankPin);
                                break;
                            case 2:
                                // Make Payment
                                System.out.print("Enter User ID: ");
                                String paymentUserId = sc.next();
                                System.out.print("Enter PIN: ");
                                int paymentPin = sc.nextInt(); 
                                User paymentUser = userSystem.getUserById(paymentUserId);
                                if (paymentUser != null) {
                                    double totalDue = paymentUser.getTotalAmountDue();
                                    if (totalDue > 0) {
                                        System.out.println("Total Amount Due: $" + totalDue);
                                        System.out.print("Enter Bank Customer ID: ");
                                        String paymentBankCustomerId = sc.next();
                                        System.out.print("Enter Bank PIN: ");
                                        int paymentBankPin = sc.nextInt();
                                        paymentUser.addPayment(paymentUserId, paymentPin, totalDue,
                                                bank.getCustomerById(paymentBankCustomerId), paymentBankPin);
                                    } else {
                                        System.out.println("No outstanding dues.");
                                    }
                                } else {
                                    System.out.println("Invalid User ID.");
                                }
                                break;
                            case 3:
                                //display user details
                                System.out.print("---------Display User Details---------");
                                System.out.print("Enter User ID: ");
                                String UserId = sc.next();
                                System.out.print("Enter PIN: ");
                                int Pin = sc.nextInt();
                                userSystem.getUserById(UserId).getDetails(UserId, Pin);
                                break;
                        }
                    }

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

    }
}
