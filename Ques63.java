class Ques63 {
    public static void main(String[] args) {
        String str = "Hello123 @World!";
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // check if alphabet (A-Z or a-z)
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                result = result + ch;
            }
        }

        System.out.println("Only Alphabets: " + result);
    }
}