public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be null or blank.");
        }
        if (year < 1886 || year > 2100) {
            throw new IllegalArgumentException("Invalid vehicle year: " + year);
        }
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }

    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: Unassigned");
        } else {
            driver.displayDriverInfo();
        }
    }
}
