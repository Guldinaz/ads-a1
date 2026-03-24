import java.util.Scanner;
public class Task2
{
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        inputArray(arr, 0, sc);
        int total = sum(arr, 0);
        double avg = total / (double) n;
        System.out.println(avg);
    }
    public static void inputArray(int[] arr, int index, Scanner sc) {
        if (index == arr.length) {
            return;
        }
        arr[index] = sc.nextInt();
        inputArray(arr, index + 1, sc);
    }
    public static int sum(int []arr, int index ){
        if  (index == arr.length)
        {
            return 0;
        }
        return arr[index] + sum(arr, index+1);
    }
}
