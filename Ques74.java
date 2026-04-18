class Ques73 {
    Node head;

    class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    void insert(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    void reverse() {
        Node prev = null, curr = head, next;

        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    void display() {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        ReverseLL list = new ReverseLL();
        list.insert(1);
        list.insert(2);
        list.insert(3);

        list.display();
        list.reverse();
        list.display();
    }
}