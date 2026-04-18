class Ques76 {
    int top = -1;
    int[] stack = new int[5];

    void push(int x) {
        if(top == stack.length - 1)
            System.out.println("Overflow");
        else
            stack[++top] = x;
    }

    void pop() {
        if(top == -1)
            System.out.println("Underflow");
        else
            System.out.println("Popped: " + stack[top--]);
    }

    void display() {
        for(int i = top; i >= 0; i--)
            System.out.print(stack[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        StackArray s = new StackArray();
        s.push(10);
        s.push(20);
        s.display();
        s.pop();
    }
}