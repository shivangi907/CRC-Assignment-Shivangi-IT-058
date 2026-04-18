import java.util.Scanner;

public class QU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input values
        System.out.print("Enter Principal (P): ");
        double P = sc.nextDouble();

        System.out.print("Enter Rate (R): ");
        double R = sc.nextDouble();

        System.out.print("Enter Time (T in years): ");
        double T = sc.nextDouble();

        // Simple Interest
        double SI = (P * R * T) / 100;

        // Compound Interest
        double A = P * Math.pow((1 + R / 100), T);
        double CI = A - P;

        // Output
        System.out.println("Simple Interest = " + SI);
        System.out.println("Compound Interest = " + CI);

        sc.close();
    }
}