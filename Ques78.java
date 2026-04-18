class Ques78 {
    int front = 0, rear = -1, size = 5;
    int[] queue = new int[size];

    void enqueue(int x) {
        if(rear == size - 1)
            System.out.println("Overflow");
        else
            queue[++rear] = x;
    }

    void dequeue() {
        if(front > rear)
            System.out.println("Underflow");
        else
            System.out.println("Deleted: " + queue[front++]);
    }

    void display() {
        for(int i = front; i <= rear; i++)
            System.out.print(queue[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        QueueArray q = new QueueArray();
        q.enqueue(10);
        q.enqueue(20);
        q.display();
        q.dequeue();
    }
}