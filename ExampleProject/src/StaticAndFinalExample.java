class Counter{
    public static int count;

    public Counter(){
        count++;
    }

    public static void countMethod(){
        System.out.println("Count object: " + Counter.count);
    }
}


public class StaticAndFinalExample {
    public static void main(String[] args){
        Counter p1 = new Counter();
        Counter p2 = new Counter();
        Counter p3 = new Counter();
        Counter p4 = new Counter();

        Counter.countMethod();
    }
}
