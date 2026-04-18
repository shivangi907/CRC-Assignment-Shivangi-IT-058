class Ques61 {
    public static void main(String[] args) {
        String str = "hello World";
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char)(ch - 32); // convert to uppercase
            }

            result = result + ch;
        }

        System.out.println("Uppercase: " + result);
    }
}