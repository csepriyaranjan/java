public class Vehicle {
    private String name;
    private String type;
    private String vehicleNumber;
    private String fuelType;
    private int mileage;
    private double baseRentalPrice;

    Vehicle(String name, String type, String vehicleNumber, String fuelType, int mileage, double baseRentalPrice) {

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Vehicle name cannot be null or empty.");
        }
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Vehicle type cannot be null or empty.");
        }
        if (vehicleNumber == null || vehicleNumber.isEmpty()) {
            throw new IllegalArgumentException("Vehicle number cannot be null or empty.");
        }
        if (fuelType == null || fuelType.isEmpty()) {
            throw new IllegalArgumentException("Fuel type cannot be null or empty.");
        }
        if (mileage < 0) {
            throw new IllegalArgumentException("Mileage cannot be negative.");
        }
        if (baseRentalPrice < 0) {
            throw new IllegalArgumentException("Base rental price cannot be negative.");
        }
        if(this instanceof Truck){
            Truck.validateName(name);
            Truck.validateType(type);
            Truck.validateFuelType(fuelType);
        }else if(this instanceof Car){
            Car.validateName(name);
            Car.validateType(type);
            Car.validateFuelType(fuelType);
        }else if(this instanceof Bike){
            Bike.validateName(name);
            Bike.validateType(type);
            Bike.validateFuelType(fuelType);
        }else{
            throw new IllegalArgumentException("Invalid vehicle type: " + type);
        }

        this.name = name;
        this.type = type;
        this.vehicleNumber = vehicleNumber;
        this.fuelType = fuelType;
        this.mileage = mileage;
        this.baseRentalPrice = baseRentalPrice;

    }

    public void getDetails() {
        System.out.println("Vehicle Name: " + name);
        System.out.println("Vehicle Type: " + type);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Mileage: " + mileage);
        System.out.println("Base Rental Price: " + baseRentalPrice);
    }

    public String getName() {
        return name;
    }
    public String getType() {
        return type;
    }
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public double getBaseRentalPrice() {
        return baseRentalPrice;
    }

    public double calculateRentalCost(int days, String name){
        if(days <= 0) {
            throw new IllegalArgumentException("Rental days must be greater than zero.");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Vehicle name cannot be null or empty.");
        }

        if(this instanceof Truck){
            Truck.validateName(name);
            switch(name.toLowerCase()){
                case "volvo":
                    return baseRentalPrice * days + 1000;
                case "scania":
                    return baseRentalPrice * days + 2000;
                case "tata":
                    return baseRentalPrice * days + 500;
                case "man":
                    return baseRentalPrice * days + 1500;
            }
        }else if(this instanceof Car){
            
            Car.validateName(name);
            switch(name.toLowerCase()){
                case "toyota":
                    return baseRentalPrice * days + 500;
                case "honda":
                    return baseRentalPrice * days + 400;
                case "ford":
                    return baseRentalPrice * days + 600;
                case "bmw":
                    return baseRentalPrice * days + 1000;
                case "audi":
                    return baseRentalPrice * days + 1200;
            }

        }else if(this instanceof Bike){
            Bike.validateName(name);
            switch(name.toLowerCase()){
                case "yamaha":
                    return baseRentalPrice * days + 200;
                case "honda":
                    return baseRentalPrice * days + 150;
                case "suzuki":
                    return baseRentalPrice * days + 100;
                case "ktm":
                    return baseRentalPrice * days + 250;
                case "royal enfield":
                    return baseRentalPrice * days + 300;
            }
        }else{
            throw new IllegalArgumentException("Invalid vehicle type: " + type);
        }
        return 0;
        
    }
}
