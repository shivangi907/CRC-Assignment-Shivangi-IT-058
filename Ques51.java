import java.util.Scanner;

public class Ques51{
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

        boolean isSymmetric = true;

        // Check symmetry
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(mat[i][j] != mat[j][i]) {
                    isSymmetric = false;
                    break;
                }
            }
            if(!isSymmetric) break;
        }

        if(isSymmetric)
            System.out.println("Matrix is Symmetric");
        else
            System.out.println("Matrix is Not Symmetric");
    }
}