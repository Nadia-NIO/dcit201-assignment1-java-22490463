
// Name: Nadia Ibrahim Olabimpe
// Student ID: 22490463
// Question 1: Encapsulation Testing

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Kojo Asante", "0559876543", "5678");

        // 1. Valid deposit
        System.out.println("Valid deposit: " + wallet1.deposit(10000));

        // 2. Invalid deposit
        System.out.println("Invalid deposit: " + wallet1.deposit(-500));

        // 3. Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        // 5. Transfer between wallets
        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 1500, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(20000, "1234"));

        // 7. Withdrawal that breaks daily limit
        System.out.println("Daily limit exceeded: "
                + wallet1.withdraw(2600, "1234"));

        // 8. Change PIN
        System.out.println("PIN changed: "
                + wallet1.changePin("1234", "4321"));

        // 9. Invalid phone number
        try {
            MoMoWallet invalidWallet = new MoMoWallet(
                    "Invalid User", "123456", "1234");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        // Display final wallet details
        System.out.println("\n--- FINAL WALLET DETAILS ---");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nWallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}
