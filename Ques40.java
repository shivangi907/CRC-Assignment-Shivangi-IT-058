import java.util.Scanner;

public class Ques40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int arr[] = new int[100];

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter position to delete (1-based): ");
        int pos = sc.nextInt();

        // Shift elements to left
        for(int i = pos - 1; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }

        n--; // decrease size

        // Print updated array
        System.out.println("Array after deletion:");
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}