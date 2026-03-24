import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean result = isPrime(num, 2);
        if (result) {
            System.out.println("Prime");
        } else {
            System.out.println("Composite");
        }
    }

    public static boolean isPrime(int n, int k) {
        if (n <= 1) {
            return false;
        }
        if (k == n) {
            return true;
        }
        if (n % k == 0) {
            return false;
        }
        return isPrime(n, k + 1);

    }

}