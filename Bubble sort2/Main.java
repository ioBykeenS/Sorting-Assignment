import java.util.Random;

public class Main {
    
    public static void main(String args[]) {
    
        BubbleSortLinkedList list = new BubbleSortLinkedList();
        
        Random rand = new Random();
        int jumlahData = 1000;
        int batasAngka = 5000; 

        for (int i = 0; i < jumlahData; i++) {
            int angkaRandom = rand.nextInt(batasAngka);
            list.add(angkaRandom);
        }

        System.out.println("Menambahkan " + jumlahData + " data random selesai.");
        
        // Menampilkan 1000 data sebelum diurutkan
        System.out.println("Linked List sebelum diurutkan:");
        list.display();


        System.out.println("\nMemulai Bubble Sort untuk " + jumlahData + " data...");
        
        long startTime = System.currentTimeMillis();

        list.bubbleSort();

        long endTime = System.currentTimeMillis();

        System.out.println("Selesai mengurutkan!");
        System.out.println("Waktu yang dibutuhkan: " + (endTime - startTime) + " milidetik.\n");

        // Menampilkan 1000 data setelah diurutkan
        System.out.println("Linked List setelah diurutkan:");
        list.display();
    }
}