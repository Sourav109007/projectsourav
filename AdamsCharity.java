import java.util.Scanner;
public class AdamsCharity {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the amount you want to donate: ");
        double donation = scanner.nextDouble();
        System.out.println("Thank you for your donation of Rs" + donation);
        System.out.print("Enter the number of donations you want to make: ");
        int n = scanner.nextInt();
        {
            for (int i = 1; i <= n; i++) {
                System.out.println("Donation " + (i * i) );
                System.out.println("Donation" + (i + i));
            }
        }
    }
}
