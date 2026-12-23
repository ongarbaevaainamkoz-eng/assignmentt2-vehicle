public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle [" + brand + "] engine roars to life.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle [" + brand + "] engine shuts off.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Motorcycle: " + brand + " (" + year + "), sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}