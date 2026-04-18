import java.util.Scanner;

public class Ques39{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int arr[] = new int[100]; // extra space

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter position (1-based): ");
        int pos = sc.nextInt();

        System.out.print("Enter value: ");
        int value = sc.nextInt();

        // Shift elements
        for(int i = n - 1; i >= pos - 1; i--) {
            arr[i + 1] = arr[i];
        }

        // Insert element
        arr[pos - 1] = value;
        n++;

        // Print updated array
        System.out.println("Updated array:");
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}