class Ques80 {
    static void checkBit(int n, int k) {
        if((n & (1 << k)) != 0)
            System.out.println("Bit is SET");
        else
            System.out.println("Bit is NOT SET");
    }

    public static void main(String[] args) {
        checkBit(5, 0); // 5 = 101
    }
}