public class Main {
    
    public static void main(String args[]) {
    
        System.out.println("### TES 1: DATA KECIL (15 data) ###");
        QuickSortLinkedList listKecil = new QuickSortLinkedList(15, 100);

        System.out.println("Linked List sebelum diurutkan:");
        listKecil.display();

        System.out.println("\nMemulai Quick Sort...");
        listKecil.quickSort();

        System.out.println("Selesai mengurutkan!");
        System.out.println("Linked List setelah diurutkan:");
        listKecil.display();
    }
}