package app;

public class Car {

	// Private properties
    private int year;
    private String make;
    private String model;
    private double odometer;
    private double engineLiters;

    
    public Car() {
        this.year = 0;
        this.make = "";
        this.model = "";
        this.odometer = 0.0;
        this.engineLiters = 0.0;
    }

    
    public Car(int year, String make, String model, double odometer, double engineLiters) {
        this.year = year;
        this.make = make;
        this.model = model;
        this.odometer = odometer;
        this.engineLiters = engineLiters;
    }

    // Getter and Setter methods

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getOdometer() {
        return odometer;
    }

    public void setOdometer(double odometer) {
        this.odometer = odometer;
    }

    public double getEngineLiters() {
        return engineLiters;
    }

    public void setEngineLiters(double engineLiters) {
        this.engineLiters = engineLiters;
    }

    
    public static void main(String[] args) {
        // Using default constructor
        Car car1 = new Car();
        car1.setYear(2025);
        car1.setMake("Toyota");
        car1.setModel("Corolla");
        car1.setOdometer(15000);
        car1.setEngineLiters(1.8);

        // Using non-default constructor
        Car car2 = new Car(2023, "Honda", "Civic", 22000, 2.0);

        // Displaying car details
        System.out.println("Car 1: " + car1.getYear() + " " + car1.getMake() + " " + car1.getModel() +
                ", Odometer: " + car1.getOdometer() + " km, Engine: " + car1.getEngineLiters() + "L");

        System.out.println("Car 2: " + car2.getYear() + " " + car2.getMake() + " " + car2.getModel() +
                ", Odometer: " + car2.getOdometer() + " km, Engine: " + car2.getEngineLiters() + "L");
    }

}
