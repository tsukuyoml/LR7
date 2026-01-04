import java.util.Scanner;

public class Timus1820 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        if (n <= k) {
            System.out.println(2);
        } else {
            int steaks = (int) Math.ceil((2.0 * n) / k);
            System.out.println(steaks);
        }
        scanner.close();
    }
}