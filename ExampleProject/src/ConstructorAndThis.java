class MathOperations{

    public static int sum1(int a, int b){
        return a+b;
    }

    public static double sum1(double a, double b){
        return a+b;
    }
}

public class ConstructorAndThis {
    public static void main(String[] args) {

        System.out.println(MathOperations.sum1(1,2));
        System.out.println(MathOperations.sum1(1.5,1.5));
    }
}
