class Ques62 {
    public static void main(String[] args) {
        String[] arr = {"Banana", "Apple", "Mango", "Cherry"};

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                
                // compare strings
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    // swap
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted Strings:");
        for (String s : arr) {
            System.out.println(s);
        }
    }
}