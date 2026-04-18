class Ques66 {

    static void changeValue(int x) {
        x = 50;
    }

    static void changeArray(int arr[]) {
        arr[0] = 99;
    }

    public static void main(String[] args) {
        int a = 10;
        changeValue(a);
        System.out.println("Value: " + a); // no change

        int arr[] = {1, 2, 3};
        changeArray(arr);
        System.out.println("Array: " + arr[0]); // changed
    }
}