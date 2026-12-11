import java.util.*;

public class Main {
    static ArrayList<String> history = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();
        SavingsAccount acc = new SavingsAccount(1001, name, 5000);

        while (true) {
            System.out.println("\n--- BANKING MANAGEMENT ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance Check");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());

            if (ch == 1) {
                System.out.print("Deposit Amount: ");
                double amt = Double.parseDouble(sc.nextLine());
                acc.deposit(amt);
                history.add("Deposited Rs." + amt);
            } else if (ch == 2) {
                System.out.print("Withdraw Amount: ");
                double amt = Double.parseDouble(sc.nextLine());
                double before = acc.getBalance();
                acc.withdraw(amt);
                if (acc.getBalance() != before) history.add("Withdrawn Rs." + amt);
            } else if (ch == 3) {
                acc.showDetails();
            } else if (ch == 4) {
                System.out.println("--- HISTORY ---");
                for (String h : history) System.out.println(h);
            } else if (ch == 5) break;
        }
        System.out.println("Thank You, " + name + "!");
    }
}

