/**
 * Utility class untuk algoritma sorting (Quick Sort dan Merge Sort)
 * Bisa digunakan untuk Team maupun Player
 */
public class SortUtils {
    
    // Counters untuk analisis kompleksitas
    public static int mergeSortRecursiveCount = 0;
    public static int mergeComparisonCount = 0;
    public static int quickSortRecursiveCount = 0;
    public static int quickComparisonCount = 0;
    public static int quickSwapCount = 0;
    
    /**
     * Reset semua counters
     */
    public static void resetCounters() {
        mergeSortRecursiveCount = 0;
        mergeComparisonCount = 0;
        quickSortRecursiveCount = 0;
        quickComparisonCount = 0;
        quickSwapCount = 0;
    }
    
    // ==================== QUICK SORT untuk TEAM ====================
    
    /**
     * Quick Sort untuk TeamLinkedList (DESCENDING berdasarkan Wins)
     */
    public static void quickSortTeams(TeamLinkedList list, int low, int high) {
        quickSortRecursiveCount++;
        if (low < high) {
            int pi = partitionTeams(list, low, high);
            quickSortTeams(list, low, pi - 1);
            quickSortTeams(list, pi + 1, high);
        }
    }
    
    private static int partitionTeams(TeamLinkedList list, int low, int high) {
        int pivot = list.get(high).w;
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            quickComparisonCount++;
            if (list.get(j).w >= pivot) {
                i++;
                quickSwapCount++;
                Team temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }
        
        quickSwapCount++;
        Team temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);
        
        return i + 1;
    }
    
    // ==================== MERGE SORT untuk PLAYER ====================
    
    /**
     * Merge Sort untuk PlayerLinkedList (DESCENDING berdasarkan PPG)
     */
    public static void mergeSortPlayers(PlayerLinkedList list, int left, int right) {
        mergeSortRecursiveCount++;
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSortPlayers(list, left, mid);
            mergeSortPlayers(list, mid + 1, right);
            mergePlayers(list, left, mid, right);
        }
    }
    
    private static void mergePlayers(PlayerLinkedList list, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        Player[] leftArray = new Player[n1];
        Player[] rightArray = new Player[n2];
        
        for (int i = 0; i < n1; i++) {
            leftArray[i] = list.get(left + i);
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = list.get(mid + 1 + j);
        }
        
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            mergeComparisonCount++;
            if (leftArray[i].ppg >= rightArray[j].ppg) {
                list.set(k, leftArray[i]);
                i++;
            } else {
                list.set(k, rightArray[j]);
                j++;
            }
            k++;
        }
        
        while (i < n1) {
            list.set(k, leftArray[i]);
            i++;
            k++;
        }
        
        while (j < n2) {
            list.set(k, rightArray[j]);
            j++;
            k++;
        }
    }
    
    // ==================== QUICK SORT untuk PLAYER ====================
    
    /**
     * Quick Sort untuk PlayerLinkedList (DESCENDING berdasarkan PPG)
     */
    public static void quickSortPlayers(PlayerLinkedList list, int low, int high) {
        quickSortRecursiveCount++;
        if (low < high) {
            int pi = partitionPlayers(list, low, high);
            quickSortPlayers(list, low, pi - 1);
            quickSortPlayers(list, pi + 1, high);
        }
    }
    
    private static int partitionPlayers(PlayerLinkedList list, int low, int high) {
        double pivot = list.get(high).ppg;
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            quickComparisonCount++;
            if (list.get(j).ppg >= pivot) {
                i++;
                quickSwapCount++;
                Player temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }
        
        quickSwapCount++;
        Player temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);
        
        return i + 1;
    }
    
    /**
     * Cetak analisis hasil sorting dan searching
     */
    // GANTI FUNGSI LAMA DENGAN INI
    /**
     * Cetak analisis hasil sorting dan searching
     */
   public static void printAnalysisResults(
                                          double elapsedTimeMerge, int mergeRecursive, int mergeCompare,
                                          double elapsedTimeQuick, int quickRecursive, int quickCompare, int quickSwap,
                                          double elapsedTimeLinear, int linearSearchComparisonCount,
                                          double elapsedTimeBinary, int binarySearchComparisonCount,
                                          double elapsedTimeMVPSearch
                                          ) {
        System.out.println("ANALISIS KOMPLEKSITAS");
        System.out.println();
        System.out.println("PERBANDINGAN SORTING:");
        System.out.println();
        System.out.println("Merge Sort:");
        System.out.println("- Waktu eksekusi: " + String.format("%.4f", elapsedTimeMerge) + " msec");
        System.out.println("- Recursive Call: " + mergeRecursive);
        System.out.println("- Perbandingan: " + mergeCompare);
        System.out.println("- Pertukaran: Tidak dihitung (merge tidak swap)");
        System.out.println();
        System.out.println("Quick Sort:");
        System.out.println("- Waktu eksekusi: " + String.format("%.4f", elapsedTimeQuick) + " msec");
        System.out.println("- Recursive Call: " + quickRecursive);
        System.out.println("- Perbandingan: " + quickCompare);
        System.out.println("- Pertukaran: " + quickSwap);
        System.out.println();
        System.out.println("PERBANDINGAN SEARCHING:");
        System.out.println();
        System.out.println("Linear Search (pada data acak):");
        System.out.println("- Waktu eksekusi: " + String.format("%.4f", elapsedTimeLinear) + " msec");
        System.out.println("- Perbandingan: " + linearSearchComparisonCount); // <-- UDAH BENER
        System.out.println();
        
        // Asumsi waktu Quick Sort adalah waktu sorting untuk Binary Search
        double totalBinarySearchTime = elapsedTimeQuick + elapsedTimeBinary;
        System.out.println("Binary Search (termasuk waktu sorting data acak):");
        System.out.println("- Waktu eksekusi total: " + String.format("%.4f", totalBinarySearchTime) + " msec");
        System.out.println("- Recursive Call saat Sorting: " + quickRecursive);
        System.out.println("- Perbandingan saat Sorting: " + quickCompare);
        System.out.println("- Pertukaran saat Sorting: " + quickSwap);
        System.out.println("- Perbandingan saat Searching: " + binarySearchComparisonCount); // <-- UDAH BENER
        System.out.println();
        System.out.println("Catatan: Binary search membutuhkan data terurut,");
        System.out.println("sehingga waktu dan operasi sorting termasuk dalam analisis.");
    }
}