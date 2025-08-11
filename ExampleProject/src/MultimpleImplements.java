interface Movable{
    void move();
}

interface Swimmable{
    void swim();
}

class Person2 implements Movable,Swimmable{
    public void move(){
        System.out.println("Move");
    }
    public void swim(){
        System.out.println("Swim");
    }

}

public class MultimpleImplements {
}
