interface Flyable{
    public void fly();
}

class Bird implements Flyable{
    public void fly(){
        System.out.println("Birds fly");
    }
}

class Airplane implements Flyable{
    public void fly(){
        System.out.println("Airplane fly");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {

    }
}
