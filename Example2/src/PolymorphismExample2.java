class Payment{
    public void pay(){

    }
}

class CreditCardPayment extends Payment{
    @Override
    public void pay(){
        System.out.println("Paying via credit card");
    }
}

class PaypalPayment extends Payment{
    @Override
    public void pay(){
        System.out.println("Paying via paypal");
    }
}

public class PolymorphismExample2 {
    public static void main(String[] args) {
        Payment payment = new CreditCardPayment();
        payment.pay();
        payment = new PaypalPayment();
        payment.pay();
    }

}
