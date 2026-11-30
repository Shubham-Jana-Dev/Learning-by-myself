package OOP;
abstract class Payment{
    abstract void pay(double amount);
}
public class Account extends Payment{
    private double balance = 1000.0;
    public double getBalance(){
        return balance;
    }
    @Override 
    void pay(double amount){
        if(amount <= balance){
            balance -= amount;
        }
    }
    public static void main(String[] args){
        
    }
}
