class Ques71 {

    static int power(int a, int b) {
        if(b == 0)
            return 1;
        return a * power(a, b - 1);
    }

    public static void main(String[] args) {
        System.out.println("Power = " + power(2, 3));
    }
}