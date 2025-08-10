class BankAccount{
    private double balance; // cannot accessible outside

    public void deposit(double amount){
        if(amount > 0) balance+=amount;
    }

    public double getBalance(){
        return balance;
    }
}

public class EncapsulationExapmle {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(500);
        System.out.println("Account: " + account.getBalance());
    }
}
