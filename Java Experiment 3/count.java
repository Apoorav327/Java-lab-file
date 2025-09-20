import java.util.Scanner;

public class count {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Apoorav 24CSU327");
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        int evenCount = 0, oddCount = 0;

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        int evenArr[] = new int[evenCount];
        int oddArr[] = new int[oddCount];
        int e = 0, o = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) {
                evenArr[e++] = arr[i];
            } else {
                oddArr[o++] = arr[i];
            }
        }

        System.out.println("Even Elements:");
        for (int i = 0; i < evenCount; i++) {
            System.out.print(evenArr[i] + " ");
        }

        System.out.println("\nOdd Elements:");
        for (int i = 0; i < oddCount; i++) {
            System.out.print(oddArr[i] + " ");
        }

        System.out.println("\nTotal even numbers: " + evenCount);
        System.out.println("Total odd numbers: " + oddCount);
    }
}
