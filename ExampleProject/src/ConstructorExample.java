class Person{
    String name;
    int age;

    public Person(String name, Integer age){
        this.name = name;
        this.age = age;
    }

    public void introduce(){
        System.out.println("Name: " + name + " Age: " + age);
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        Person p1 = new Person("kaan",23);
        Person p2 = new Person("murat",32);
        Person p3 = new Person("fatih",12);
        p1.introduce();
        p2.introduce();
        p3.introduce();
    }
}
