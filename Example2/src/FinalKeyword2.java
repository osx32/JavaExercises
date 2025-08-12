class MathUnits{
    final Double PI = 3.14;

    public final void calculateCircleArea(){
        System.out.println("PI " + PI);
    }
}

public class FinalKeyword2 {
    public static void main(String[] args) {
        MathUnits math = new MathUnits();
        math.calculateCircleArea();
    }

}
