import java.util.Scanner;

public class Ques41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // First array
        System.out.print("Enter size of first array: ");
        int n = sc.nextInt();
        int arr1[] = new int[n];

        System.out.println("Enter elements of first array:");
        for(int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        // Second array
        System.out.print("Enter size of second array: ");
        int m = sc.nextInt();
        int arr2[] = new int[m];

        System.out.println("Enter elements of second array:");
        for(int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        // Merge array
        int merged[] = new int[n + m];

        for(int i = 0; i < n; i++) {
            merged[i] = arr1[i];
        }

        for(int i = 0; i < m; i++) {
            merged[n + i] = arr2[i];
        }

        // Print merged array
        System.out.println("Merged array:");
        for(int i = 0; i < n + m; i++) {
            System.out.print(merged[i] + " ");
        }
    }
}