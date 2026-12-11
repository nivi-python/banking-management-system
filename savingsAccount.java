// Inheritance - Account la irundhu varudhu
public class SavingsAccount extends Account {
    public SavingsAccount(int accNo, String name, double bal) {
        super(accNo, name, bal);
    }

    @Override
    public void showDetails() {
        System.out.println("--- SAVINGS ACCOUNT ---");
        super.showDetails();
    }
}
