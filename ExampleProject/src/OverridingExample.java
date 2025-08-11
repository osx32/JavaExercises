class Vehicle1{
    public void start(){
        System.out.println("Engines working");
    }
}

class Car1 extends Vehicle1{
    @Override
    public void start(){
        System.out.println("Cars working");
    }
}

class Bike1 extends Vehicle1{
    @Override
    public void start(){
        System.out.println("Bikes working");
    }
}


public class OverridingExample {
    public static void main(String[] args) {
        Vehicle1 vehicle = new Vehicle1();
        Car1 car = new Car1();
        Bike1 bike = new Bike1();

        vehicle.start();
        car.start();
        bike.start();
    }
}
