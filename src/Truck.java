public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        if (numAxles <= 0) {
            throw new IllegalArgumentException("Number of axles must be positive.");
        }
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck [" + brand + "] heavy diesel engine starts (" + numAxles + " axles).");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck [" + brand + "] heavy diesel engine stops.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Truck: " + brand + " (" + year + "), capacity: " + capacity + "t, axles: " + numAxles);
    }
}