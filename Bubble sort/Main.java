public class Main {
    
    public static void main(String args[]) {
    
        BubbleSortLinkedList list = new BubbleSortLinkedList(64, 34, 25, 12, 22, 11, 90);

        System.out.println("Linked List sebelum diurutkan:");
        list.display();

        list.bubbleSort();

        System.out.println("Linked List setelah diurutkan:");
        list.display();
    }
}