class Ques65 {

    static boolean isPrime(int n) {
        if (n <= 1)
            return false;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int num = 7;

        if (isPrime(num))
            System.out.println("Prime Number");
        else
            System.out.println("Not Prime Number");
    }
}