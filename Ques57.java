class Ques57 {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Hll";

        char[] ch1 = str1.toCharArray();
        char[] ch2 = str2.toCharArray();

        int i = 0;
        int result = 0;

        while (i < ch1.length && i < ch2.length) {
            if (ch1[i] != ch2[i]) {
                result = ch1[i] - ch2[i];
                break;
            }
            i++;
        }

        // If all characters matched so far
        if (result == 0) {
            result = ch1.length - ch2.length;
        }

        if (result == 0)
            System.out.println("Strings are equal");
        else if (result > 0)
            System.out.println("String1 is greater than String2");
        else
            System.out.println("String1 is smaller than String2");
    }
}