public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors <= 0) {
            throw new IllegalArgumentException("Doors must be positive.");
        }
        if (fuelType == null || fuelType.isBlank()) {
            throw new IllegalArgumentException("Fuel type cannot be null or blank.");
        }
        this.doors = doors;
        this.fuelType = fuelType;
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car [" + brand + "] engine starts smoothly (" + fuelType + ").");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car [" + brand + "] engine stops.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Car: " + brand + " (" + year + "), doors: " + doors + ", fuel: " + fuelType);
    }
}