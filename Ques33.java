class Ques33 {
    public static void main(String[] args) {
        int n = 5; // number of rows

        for (int i = 0; i < n; i++) {

            // print spaces
            for (int j = 1; j < n - i; j++) {
                System.out.print(" ");
            }

            int num = 1;

            // print numbers
            for (int k = 0; k <= i; k++) {
                System.out.print(num + " ");
                num = num * (i - k) / (k + 1);
            }

            System.out.println();
        }
    }
}