
/*
 * Name: Pamela Bonsu Saamah Osei
 * Student ID: 22439571
 * Question: 1 - Encapsulation
 */

public class WalletTest {

    public static void main(String[] args) {

        // Create two mobile money wallets
        MoMoWallet wallet1 = new MoMoWallet(
            "Ama Mensah", "0241234567", "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
            "Kojo Mensah", "0209876543", "5678"
        );

        // Test a valid deposit
        System.out.println("Valid deposit: "
                + wallet1.deposit(10000));

        // Test an invalid deposit
        System.out.println("Invalid deposit: "
                + wallet1.deposit(-500));

        // Test withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));

        // Test a successful withdrawal
        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        // Test a successful transfer
        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 500, "1234"));

        // Test withdrawal above available balance
        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(9000, "1234"));

        // Another successful withdrawal
        System.out.println("Another successful withdrawal: "
                + wallet1.withdraw(3000, "1234"));

        // Test the daily withdrawal limit
        // Previous withdrawals total GHS 4,500.
        // An additional GHS 600 would exceed GHS 5,000.
        System.out.println("Daily limit test: "
                + wallet1.withdraw(600, "1234"));

        // Test changing the PIN
        System.out.println("PIN change: "
                + wallet1.changePin("1234", "4321"));

        // Test an invalid phone number
        try {
            MoMoWallet wallet3 = new MoMoWallet(
                "Kofi", "1234567890", "1111"
            );

            System.out.println(wallet3);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        // Display final wallet details
        System.out.println("\nFINAL WALLET DETAILS");

        System.out.println(wallet1);
        System.out.println(wallet2);

        // Display transaction counts
        System.out.println("Wallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}
