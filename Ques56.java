class Ques56 {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "World";

        char[] ch1 = str1.toCharArray();
        char[] ch2 = str2.toCharArray();

        char[] result = new char[ch1.length + ch2.length];

        int i = 0;

        // Copy first string
        for (int j = 0; j < ch1.length; j++) {
            result[i++] = ch1[j];
        }

        // Copy second string
        for (int j = 0; j < ch2.length; j++) {
            result[i++] = ch2[j];
        }

        String finalString = new String(result);

        System.out.println("Concatenated String: " + finalString);
    }
}