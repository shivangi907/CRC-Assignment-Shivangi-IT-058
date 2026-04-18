import java.util.Scanner;

public class Ques53{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int A[][] = new int[r][c];
        int B[][] = new int[r][c];

        // Input Matrix A
        System.out.println("Enter first matrix:");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // Input Matrix B
        System.out.println("Enter second matrix:");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        boolean isEqual = true;

        // Compare matrices
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                if(A[i][j] != B[i][j]) {
                    isEqual = false;
                    break;
                }
            }
            if(!isEqual) break;
        }

        if(isEqual)
            System.out.println("Matrices are Equal");
        else
            System.out.println("Matrices are Not Equal");
    }
}