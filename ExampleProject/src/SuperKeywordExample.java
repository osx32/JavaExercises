class Parent{
    public Parent(){
        System.out.println("Parent created");
    }
}

class Child extends Parent{
    public Child(){
        super();
    }
}

public class SuperKeywordExample {
    public static void main(String[] args) {
        Child child = new Child();
    }

}
