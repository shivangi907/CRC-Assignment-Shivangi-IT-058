import java.util.Scanner;

public class Ques50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int mat[][] = new int[r][c];

        // Input matrix
        System.out.println("Enter matrix:");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        // Transpose
        int transpose[][] = new int[c][r];

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                transpose[j][i] = mat[i][j];
            }
        }

        // Print transpose
        System.out.println("Transpose of matrix:");
        for(int i = 0; i < c; i++) {
            for(int j = 0; j < r; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
}