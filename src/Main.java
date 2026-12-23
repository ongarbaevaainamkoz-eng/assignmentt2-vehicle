public class Main {
    public static void main(String[] args) {
        Driver alice = new Driver("Alice Johnson", "DL-90412");
        Driver bob = new Driver("Bob Smith", "DL-33189");

        Car car = new Car("Toyota Camry", 2023, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Yamaha MT-07", 2022, false);
        Truck truck = new Truck("Volvo FH16", 2024, 28.5, 4);

        // Aggregation: Alice drives both the car and the motorcycle
        car.setDriver(alice);
        motorcycle.setDriver(alice);
        truck.setDriver(bob);

        Vehicle[] fleet = {car, motorcycle, truck};

        for (Vehicle vehicle : fleet) {
            if (vehicle == null) {
                continue;
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println("----------------------------------------");
        }
    }
}