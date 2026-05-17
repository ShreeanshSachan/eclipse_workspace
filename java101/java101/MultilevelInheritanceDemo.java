package java101;

class Vehicle {
    protected String brand;
    
    public Vehicle(String brand) {
        this.brand = brand;
    }
    
    public void start() {
        System.out.println(brand + " vehicle started");
    }
}

class Car extends Vehicle {
    private int doors;
    
    public Car(String brand, int doors) {
        super(brand);
        this.doors = doors;
    }
    
    public void accelerate() {
        System.out.println(brand + " car accelerating");
    }
}

class SportsCar extends Car {
    private double topSpeed;
    
    public SportsCar(String brand, int doors, double topSpeed) {
        super(brand, doors);
        this.topSpeed = topSpeed;
    }
    
    public void race() {
        System.out.println("Sports car racing at " + topSpeed + " km/h");
    }
}

class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        SportsCar sportsCar = new SportsCar("Ferrari", 2, 350);
        sportsCar.start();
        sportsCar.accelerate();
        sportsCar.race();
    }
}
