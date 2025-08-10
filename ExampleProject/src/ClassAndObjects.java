class Car{
    public String marka;
    public Integer model;
    public Integer year;

    public void start(){
        System.out.println("Car is work");
    }

}

public class ClassAndObjects {
    public static void main(String[] args) {
        Car mazda = new Car();
        Car chevrolet = new Car();

        mazda.start();
        chevrolet.start();

    }
}
