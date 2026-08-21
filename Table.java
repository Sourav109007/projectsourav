import java.util.Scanner;
public class Table {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num1 = scanner.nextInt();
        {
            for (int i = 1; i <= 10; i++) {
                System.out.println(num1 + " * " + i + " = " + (num1 * i));
            }
        }
    }
}