public class AccountTest {
    public static void main(String[] args) {

    SavingsAccount sa0001 = new SavingsAccount();
    sa0001.balance = 3000;
    sa0001.name = "Azra";
    sa0001.displayCustomers();
    System.out.println("");

    SavingsAccount sa0002 = new SavingsAccount();
    sa0002.balance = 2000;
    sa0002.name = "Gita";
    sa0002.displayCustomers();
    System.out.println("");

    SavingsAccount sa0003 = new SavingsAccount();
    sa0003.balance = 5000;
    sa0003.name = "Nilam";
    sa0003.interestRate = 0.1;
    sa0003.displayCustomers();
    System.out.println("");
        
    }
    
}
