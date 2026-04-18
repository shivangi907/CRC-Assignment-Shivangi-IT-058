class Ques75 {
    Node head;

    class Node {
        int data;
        Node prev, next;
        Node(int d) { data = d; }
    }

    void insert(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null)
            temp = temp.next;

        temp.next = newNode;
        newNode.prev = temp;
    }

    void display() {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        DoublyLL list = new DoublyLL();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.display();
    }
}