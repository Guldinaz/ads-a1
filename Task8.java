import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        boolean result = checkDigits(s, 0);
        if (result) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    public static boolean checkDigits(String s, int index) {
        if (index == s.length()) {
            return true;
        }
        char c = s.charAt(index);
        if (c < '0' || c > '9') {
            return false;
        }
        return checkDigits(s, index + 1);
    }
}