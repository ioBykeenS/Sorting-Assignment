import java.util.Random;

public class QuickSortLinkedList {

    Node head;

    public QuickSortLinkedList() {
        this.head = null;
    }

    public QuickSortLinkedList(int... dataAwal) {
        this();
        if (dataAwal != null) {
            for (int data : dataAwal) {
                this.add(data);
            }
        }
    }

    public QuickSortLinkedList(int jumlahData, int batasAngka) {
        this();
        Random rand = new Random();

        for (int i = 0; i < jumlahData; i++) {
            int angkaRandom = rand.nextInt(batasAngka);
            this.add(angkaRandom);
        }
        System.out.println("Membuat " + jumlahData + " data random selesai.");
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

    public void quickSort() {
        this.head = quickSortRecursive(this.head);
    }

    private Node quickSortRecursive(Node start) {
        if (start == null || start.next == null) {
            return start;
        }
        Node pivot = start;
        Node smallerHead = new Node(0);
        Node smallerTail = smallerHead;
        Node largerHead = new Node(0);
        Node largerTail = largerHead;
        Node current = start.next;

        while (current != null) {
            if (current.data < pivot.data) {
                smallerTail.next = current;
                smallerTail = current;
            } else {
                largerTail.next = current;
                largerTail = current;
            }
            current = current.next;
        }
        smallerTail.next = null;
        largerTail.next = null;

        Node sortedSmaller = quickSortRecursive(smallerHead.next);
        Node sortedLarger = quickSortRecursive(largerHead.next);

        if (sortedSmaller == null) {
            pivot.next = sortedLarger;
            return pivot;
        }

        Node tailOfSmaller = getTail(sortedSmaller);
        tailOfSmaller.next = pivot;
        pivot.next = sortedLarger;
        
        return sortedSmaller;
    }

    private Node getTail(Node node) {
        if (node == null) return null;
        while (node.next != null) {
            node = node.next;
        }
        return node;
    }
}