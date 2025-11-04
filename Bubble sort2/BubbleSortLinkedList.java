public class BubbleSortLinkedList {

    Node head;

    public BubbleSortLinkedList() {
        this.head = null;
    }

    public BubbleSortLinkedList(int... dataAwal) {
        this.head = null; 
        if (dataAwal != null) {
            for (int data : dataAwal) {
                this.add(data);
            }
        }
    }

    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
    }

    public void display() {
        Node temp = head;
        if (temp == null) {
            System.out.println("List kosong");
            return;
        }
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    private int getLength() {
        int n = 0;
        Node temp = head;
        while (temp != null) {
            n++;
            temp = temp.next;
        }
        return n;
    }

    public void bubbleSort() {
        if (head == null || head.next == null) {
            return;
        }

        int n = getLength();
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            Node current = head;
            swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (current.next != null) {
                    if (current.data > current.next.data) {
                        int temp = current.data;
                        current.data = current.next.data;
                        current.next.data = temp;
                        swapped = true;
                    }
                    current = current.next;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}