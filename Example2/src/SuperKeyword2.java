class Vehicle2{
    public Integer maxSpeed;

    public Vehicle2(Integer maxSpeed) {
        this.maxSpeed = maxSpeed;
        display(maxSpeed);
    }

    public void display(Integer maxSpeed){

        System.out.println("Max Speed: " + maxSpeed);
    }
}

class Car2 extends Vehicle2{
    public Car2(Integer maxSpeed){
        super(maxSpeed);
    }
}


public class SuperKeyword2 {
    public static void main(String[] args) {
        Car2 toyota = new Car2(280);
    }
}
