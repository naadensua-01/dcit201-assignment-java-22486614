// Name: Nartey Naa Densua Otoo
// Student Id: 22486614
// Question 1


public class WalletTest {
  public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0244123567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Deposit 0: " + ama.deposit(0));

        System.out.println("--- Withdrawals ---");
        System.out.println("Withdraw 100, wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 0: " + ama.withdraw(0, "1234"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));

        System.out.println("--- Transfers ---");
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 50, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 50, "1234"));

        System.out.println("--- Limits ---");
        System.out.println("Kofi withdraws 1000 (more than balance): " + kofi.withdraw(1000, "5678"));
        System.out.println("Ama withdraws 4500 (breaks daily limit): " + ama.withdraw(4500, "1234"));

        System.out.println("--- Change PIN ---");
        System.out.println("Wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("New PIN too short: " + ama.changePin("1234", "12"));
        System.out.println("Correct change: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw 100 with old PIN: " + ama.withdraw(100, "1234"));
        System.out.println("Withdraw 100 with new PIN: " + ama.withdraw(100, "4321"));

        System.out.println("--- Invalid wallets ---");
        try {
            new MoMoWallet("Yaw", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Esi", "0551234567", "12ab");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("--- Final details ---");
        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama's name: " + ama.getOwnerName());
        System.out.println("Ama's phone: " + ama.getPhoneNumber());
        System.out.println("Ama's balance: " + ama.getBalance());
        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
    }
}
