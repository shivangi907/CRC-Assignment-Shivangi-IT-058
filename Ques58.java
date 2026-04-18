class Ques58 {
    public static void main(String[] args) {
        String str = "Hello";
        char[] ch = str.toCharArray();

        int start = 0;
        int end = ch.length - 1;

        while (start < end) {
            // swap characters
            char temp = ch[start];
            ch[start] = ch[end];
            ch[end] = temp;

            start++;
            end--;
        }

        String reversed = new String(ch);

        System.out.println("Reversed String: " + reversed);
    }
}