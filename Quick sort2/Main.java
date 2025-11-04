public class Main {
    
    public static void main(String args[]) {
    
        int jumlah = 2000;
        int batas = 10000;
            
        System.out.println(" TES 2: DATA SEDANG (" + jumlah + " data)");
        QuickSortLinkedList listBesar = new QuickSortLinkedList(jumlah, batas);

        System.out.println("\nLinked List sebelum diurutkan:");
        listBesar.display();

        System.out.println("\nMemulai Quick Sort untuk " + jumlah + " data...");
        
        long startTime = System.currentTimeMillis();
        listBesar.quickSort();
        long endTime = System.currentTimeMillis();

        System.out.println("Selesai mengurutkan!");
        System.out.println("Waktu yang dibutuhkan: " + (endTime - startTime) + " milidetik.");

        System.out.println("\nLinked List setelah diurutkan:");
        listBesar.display();
    }
}