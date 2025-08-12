class Car{
    public String model;
    public Integer kmh;
    public Long price;



    public Car(String model){
        this.model = model;
    }

    public Car(Integer kmh){
        this.kmh = kmh;
    }

    public Car(Long price){
        this.price = price;
    }
}


public class ConstructorAndOverloading {
    public static void main(String[] args) {
        Car toyota = new Car("Supra");
        Car mazda = new Car(250);
        Car TOG = new Car(23423432432L);

        System.out.println(toyota.model);
        System.out.println(mazda.kmh);
        System.out.println(TOG.price);
    }
}