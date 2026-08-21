public class CheckPalindromNumber {
    public static void main(String[] args) {
        int number = 12345;
        
        for (int i = number / 10; i < number; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("reverse number: " + number);
            }
            
        }
    }
}
