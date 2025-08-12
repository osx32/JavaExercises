class Engine3{
    public Integer kmh;
    public Integer horsePower;

    Engine3(Integer kmh, Integer horsePower){
        this.kmh = kmh;
        this.horsePower = horsePower;
    }
}

class Car3{
    public Engine3 engine;
    public Car3(Integer kmh, Integer horsePower){
        this.engine = new Engine3(kmh, horsePower);

    }
}

public class CompositionExample2 {
    public static void main(String[] args) {
        Car3 car = new Car3(280,1000);
        System.out.println(car.engine.kmh);
        System.out.println(car.engine.horsePower);
    }
}
