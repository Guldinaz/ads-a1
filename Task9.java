import java.util.Scanner;
public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int result = countChars(s, 0);

        System.out.println(result);
    }

    public static int countChars(String s, int index) {
        if (index == s.length()) {
            return 0;
        }
        return 1 + countChars(s, index + 1);
    }
}