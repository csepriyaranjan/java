class ElectricityBill {
    double unitsConsumed;
    static final double RATE_PER_UNIT = 8.0;
    
    ElectricityBill(double unitsConsumed) {
        this.unitsConsumed = unitsConsumed;
    }
    
    double calculateBill() {
        return unitsConsumed * RATE_PER_UNIT;
    }
}