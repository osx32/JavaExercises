abstract class Animal1{
    public void makeSound(){ }
}

class Dog2 extends Animal1{
    @Override
    public void makeSound() {
        System.out.println("Dog ");
    }
}

class Cat2 extends Animal1{
    @Override
    public void makeSound(){
        System.out.println("Cat ");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        Dog2 dog2 = new Dog2();
        Cat2 cat2 = new Cat2();

        dog2.makeSound();
        cat2.makeSound();
    }
}
