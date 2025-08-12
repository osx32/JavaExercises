class Animal{

}

class Dog extends Animal{
    public void bark(){
        System.out.println("Barking...");
    }
}

class Cat extends Animal{
    public void meow(){
        System.out.println("Meow...");
    }
}



public class InheritanceExample2 {
    public static void main(String[] args) {
        Dog rex = new Dog();
        Cat mavis = new Cat();
        rex.bark();
        mavis.meow();

    }
}
