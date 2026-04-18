import java.util.Scanner;

public class Ques52{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size (n for n x n matrix): ");
        int n = sc.nextInt();

        int mat[][] = new int[n][n];

        // Input matrix
        System.out.println("Enter matrix:");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        int sum = 0;

        // Primary diagonal sum
        for(int i = 0; i < n; i++) {
            sum += mat[i][i];
        }

        System.out.println("Sum of primary diagonal: " + sum);
    }
}