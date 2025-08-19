public class SavingsAccount {
public double balance;
public double interestRate = 0.03;
public String name;

public void displayCustomers(){
    System.out.println("Customer: " + name);
    System.out.println("Balance: " + balance);
    System.out.println("Rate: " + interestRate);
}
    
}
