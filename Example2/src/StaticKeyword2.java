class Counter{
    static int counter = 0;

    public Counter(){
        counter++;
    }

    public static void show(){
        System.out.println("Total number : " + counter);
    }
}

public class StaticKeyword2 {
    public static void main(String[] args) {
        Counter counter = new Counter();
        Counter counter2 = new Counter();
        Counter.show();
    }
}
