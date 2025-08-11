//Engine class
class Engine{
    private String type;

    public Engine(String type){
        this.type = type;
    }

    public void start(){
        System.out.println(type + " engine working");
    }
}

//Car class Has-a Engine class
class Car2{
    private Engine engine; //Composition
    private String model;

    public Car2(String model, String enginType){
        this.model = model;
        this.engine = new Engine(enginType); // Creating Engine object
    }

    public void startCar(){
        System.out.println(model + " car starting");
        engine.start();
    }
}



public class CompositionExample {
    public static void main(String[] args) {
        Car2 toyota = new Car2("Toyota", "V12");
        toyota.startCar();
    }
}
