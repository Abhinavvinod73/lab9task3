public class MainApp {
    public static void main(String[] args) {

        Account account = new Account("Abhinav", 500, "ACC-001");

        try {

            account.transfer(1000);
        } catch (NotEnoughMoneyException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Caught general exception: " + e.getMessage());
        } finally {
            System.out.println("Final account balance: " + account.getBalance());
        }
    }
}