class BankAccount{
    private int balance = 0;

    public int getBalance(){
        return balance;
    }

    public void setBalance(int moreMoney){
        balance+=moreMoney;
    }
}

public class EncapsulationExample {
    public static void main(String[] args){
        BankAccount garanti = new BankAccount();
        System.out.println(garanti.getBalance());
        garanti.setBalance(500);
        System.out.println((garanti.getBalance()));
    }
}
