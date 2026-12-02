
import java.util.Scanner;

public class BankResultDemo{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your address: ");
        String address = sc.nextLine();

        System.out.print("Enter your phone number: ");
        long phone = sc.nextLong();

        System.out.print("Enter your initial deposit balance: ");
        double initialBalance = sc.nextDouble();
       
        BankResult obj = new BankResult(
            name, address, phone, initialBalance
        );

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n**** Select an Option from Below ****");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Show Balance");
            System.out.println("4. Exit");

            System.out.print("Enter your option [1-4]: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter your withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();

                    obj.withdraw(withdrawAmount);
                    break;

                case 2:
                    System.out.print("Enter deposit money: ");
                    double depositAmount = sc.nextDouble();

                    obj.deposit(depositAmount);
                    break;

                case 3:
                    obj.showBalance();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }

        sc.close();
    }
}
