abstract class Bank {
    abstract void getInterestRate();
}

class ZiraatBank extends Bank{
    @Override
    void getInterestRate(){
        System.out.println("Interest Rate 21");
    }
}

class GarantiBank extends Bank{
    @Override
    void getInterestRate(){
        System.out.println("Interest Rate 23");
    }
}


public class AbstractExample2 {
    public static void main(String[] args) {
        ZiraatBank ziraat = new ZiraatBank();
        GarantiBank garanti = new GarantiBank();
        ziraat.getInterestRate();
        garanti.getInterestRate();
    }
}
