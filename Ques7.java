import java.util.Scanner;

public class Ques7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input radius
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        // Calculations
        double area = Math.PI * r * r;
        double circumference = 2 * Math.PI * r;

        // Output
        System.out.println("Area of Circle = " + area);
        System.out.println("Circumference of Circle = " + circumference);

        sc.close();
    }
}