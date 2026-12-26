// Name: Augustina Wokpeh | Student ID: 22459212 | Question: 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(4000));
        System.out.println("Invalid deposit (zero): " + ama.deposit(0));
        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(500, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer to Kwame: " + ama.transfer(kwame, 1000, "1234"));
        System.out.println("Withdrawal larger than balance: " + ama.withdraw(3000, "1234"));

        // Ama has withdrawn GHS 1,500 so far. This request would take the total above GHS 5,000.
        System.out.println("Withdrawal breaking daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Withdrawal using new PIN: " + ama.withdraw(500, "4321"));

        try {
            new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid phone number caught: " + exception.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println(ama);
        System.out.println(kwame);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kwame transactions: " + kwame.getTransactionCount());
    }
}
