abstract class Vehicle {
    private String driver;
    private String model;
    private int year;
    
    public Vehicle(String make, String model, int year) {
        this.driver = driver;
        this.model = model;
        this.year = year;
    }
    public abstract void drive();
}

class RaceCar extends Vehicle {
    private int speed;
    public RaceCar(String driver, String model, int year, int speed) {
        super(driver, model, year);
        this.speed = speed;
    }
}

@Override
public void drive() {
    System.out.println("Driving racecar...");
}

public int getNumSpeed() {
    return numSpeed;
}

class Truck extends Vehicle {
    private int payloadCapacity;
    public Truck(String driver, String model, int year, int payloadCapacity) {
        super(driver, model, year);
        this.payloadCapacity = payloadCapacity;
    }
}

@Override
public void drive() {
    System.out.println("Driving Truck...");
}

public int getpayloadCapacity() {
    return payloadCapacity;
}

public class Main1 {
    public static void main(String[] args) {
        Vehicle racecar = new RaceCar("Bugatti Chiron Super Sport", "Koenigsegg Jesko Absolut", 2020, 2016);
        Vehicle truck = new Truck("Ford", "F-150", 2023, 2000);
        
        racecar.drive();
        truck.drive();
    }
}