class Engine3{
    public void start(){
        System.out.println("Engine working on engine class");
    }

    public Engine3(){
        start();
    }
}

class Car3{
    public Engine3 engine;
    public Car3(){
        this.engine = new Engine3();
    }
}

public class Composition2Example {
    public static void main(String[] args) {
        Car3 mazda = new Car3();

    }
}
