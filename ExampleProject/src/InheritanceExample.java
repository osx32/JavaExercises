class Animal{
    public void sound(){
        System.out.println("Animal sound");
    }
}

class Cat extends Animal{
    public void sound(){
        System.out.println("Cat sound");
    }
}

class Dog extends Animal{
    public void sound(){
        System.out.println("Dog sound");
    }
}


public class InheritanceExample {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Cat cat = new Cat();
        Dog dog = new Dog();

        animal.sound();
        cat.sound();
        dog.sound();

    }
}
