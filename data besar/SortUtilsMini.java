/**
 * Utility class untuk algoritma sorting (Bubble Sort dan Insertion Sort)
 * Dibuat khusus untuk PlayerLinkedList (Inefficient by design).
 */
public class SortUtilsMini {

    /**
     * Bubble Sort untuk PlayerLinkedList (DESCENDING berdasarkan PPG)
     * Ini bakal jadi O(n^3) karena get/set di Linked List!
     */
    public static void bubbleSortPlayers(PlayerLinkedList list) {
        int n = list.size;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Ambil 2 player (2x O(n) operation)
                Player player1 = list.get(j);
                Player player2 = list.get(j + 1);
                
                // Bandingkan (Descending)
                if (player1.ppg < player2.ppg) {
                    // Swap (2x O(n) operation)
                    list.set(j, player2);
                    list.set(j + 1, player1);
                }
            }
        }
    }

    /**
     * Insertion Sort untuk PlayerLinkedList (DESCENDING berdasarkan PPG)
     * Ini juga bakal jadi O(n^3) karena get/set di Linked List!
     */
    public static void insertionSortPlayers(PlayerLinkedList list) {
        int n = list.size;
        for (int i = 1; i < n; ++i) {
            Player key = list.get(i); // O(n) operation
            int j = i - 1;

            // Geser elemen
            // list.get(j) adalah O(n) operation di DALAM loop!
            while (j >= 0 && list.get(j).ppg < key.ppg) {
                list.set(j + 1, list.get(j)); // 2x O(n) operation
                j = j - 1;
            }
            list.set(j + 1, key); // O(n) operation
        }
    }
}