import java.util.Scanner;

public class Ques48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int mat1[][] = new int[r][c];
        int mat2[][] = new int[r][c];
        int sum[][] = new int[r][c];

        // Input first matrix
        System.out.println("Enter first matrix:");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                mat1[i][j] = sc.nextInt();
            }
        }

        // Input second matrix
        System.out.println("Enter second matrix:");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                mat2[i][j] = sc.nextInt();
            }
        }

        // Addition
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                sum[i][j] = mat1[i][j] + mat2[i][j];
            }
        }

        // Print result
        System.out.println("Sum of matrices:");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
    }
}