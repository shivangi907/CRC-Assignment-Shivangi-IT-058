class Ques32 {
    public static void main(String[] args) {
        int n = 5; // number of rows (half diamond)

        // upper pyramid
        for (int i = 1; i <= n; i++) {
            
            // spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // stars
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // lower inverted pyramid
        for (int i = n - 1; i >= 1; i--) {
            
            // spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // stars
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}