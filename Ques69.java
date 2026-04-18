class Ques69 {

    static void toh(int n, char from, char to, char aux) {
        if(n == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
            return;
        }
        toh(n-1, from, aux, to);
        System.out.println("Move disk " + n + " from " + from + " to " + to);
        toh(n-1, aux, to, from);
    }

    public static void main(String[] args) {
        toh(3, 'A', 'C', 'B');
    }
}