import java.util.Scanner;
public class BankOpining {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Bread Pokoda Bank: ");
        
        System.out.print("Enter Name:");
        int x = scanner.nextInt();
        System.out.print("Enter Your Age");
        int y = scanner.nextInt();
        System.out.print("Saving Account(1), Current Account(2)");
        int z = scanner.nextInt();
        System.out.print("Account Balance Deposite");
        int a = scanner.nextInt();  
        System.out.print("Bank Is Open");
        int b = scanner.nextInt();
        {
            for (int i = 1; i <= 1; i++) {
                System.out.println("Your Name: " + x);
                System.out.println("Your Age: " + y);
                System.out.println("Account Type: " + z);
                System.out.println("Account Balance: " + a);
                System.out.println("Bank Is Open: " + b);
            }
        }
        



    }
}
