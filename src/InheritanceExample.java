class Animal{
    void sound(){
        System.out.println("Animal make sound");
    }
}

class Dog extends Animal{
    void sound(){
        System.out.println("Dog make sound");
    }
}

public class InheritanceExample {
    public static void main(String[] args) {

        Dog dog = new Dog();
        dog.sound();
    }
}
