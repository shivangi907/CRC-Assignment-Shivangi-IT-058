class Ques54 {
    public static void main(String[] args) {
        String str = "Hello";
        int count = 0;

        char[] ch = str.toCharArray();

        for (char c : ch) {
            count++;
        }

        System.out.println("Length of string = " + count);
    }
}