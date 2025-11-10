/**
 * Program utama untuk menganalisis data tim dan pemain NBA
 * menggunakan Single Linked List dengan algoritma sorting dan searching
 *
 * VERSI 30 DATA (3 TIM) - DENGAN LOGIKA COUNTER YANG SUDAH DI-FIX
 */
public class NBATeamsLinkedList {

    public static void main(String[] args) {
        // ==================== INISIALISASI DATA (3 TIM, 30 PEMAIN) ====================

        // Data 3 tim NBA
        TeamLinkedList teams = new TeamLinkedList();
        teams.add(new Team("Boston Celtics", 82, 64, 18, 9887, 3657, 2201));
        teams.add(new Team("Golden State Warriors", 82, 46, 36, 9660, 3845, 2386));
        teams.add(new Team("Los Angeles Lakers", 82, 47, 35, 9679, 3534, 2328));

        // Data 30 pemain dari 3 tim
        PlayerLinkedList allPlayers = new PlayerLinkedList();

        // Boston Celtics
        allPlayers.add(new Player("Jayson Tatum", 0, 11933, 1851, 3862, 513));
        allPlayers.add(new Player("Jaylen Brown", 7, 9809, 1492, 2901, 558));
        allPlayers.add(new Player("Kristaps Porzingis", 8, 8676, 777, 3614, 452));
        allPlayers.add(new Player("Derrick White", 9, 5635, 2221, 1819, 481));
        allPlayers.add(new Player("Jrue Holiday", 4, 14972, 6088, 3892, 975));
        allPlayers.add(new Player("Al Horford", 42, 14613, 3629, 8694, 1078));
        allPlayers.add(new Player("Payton Pritchard", 11, 1827, 461, 510, 258));
        allPlayers.add(new Player("Sam Hauser", 30, 1152, 151, 461, 203));
        allPlayers.add(new Player("Luke Kornet", 40, 1269, 237, 792, 230));
        allPlayers.add(new Player("Xavier Tillman", 26, 1238, 259, 874, 218));

        // Golden State Warriors
        allPlayers.add(new Player("Stephen Curry", 30, 24857, 5132, 6389, 956));
        allPlayers.add(new Player("Klay Thompson", 11, 15372, 1856, 3098, 793));
        allPlayers.add(new Player("Draymond Green", 23, 7476, 5493, 6089, 813));
        allPlayers.add(new Player("Andrew Wiggins", 22, 12903, 1782, 3169, 706));
        allPlayers.add(new Player("Jonathan Kuminga", 0, 2411, 417, 1076, 208));
        allPlayers.add(new Player("Brandin Podziemski", 2, 703, 278, 429, 74));
        allPlayers.add(new Player("Trayce Jackson-Davis", 32, 541, 79, 390, 68));
        allPlayers.add(new Player("Moses Moody", 4, 1374, 255, 598, 204));
        allPlayers.add(new Player("Kevon Looney", 5, 2928, 977, 3350, 523));
        allPlayers.add(new Player("Gary Payton II", 1, 1335, 336, 736, 241));

        // Los Angeles Lakers
        allPlayers.add(new Player("LeBron James", 23, 40147, 11059, 11099, 1500));
        allPlayers.add(new Player("Anthony Davis", 3, 17595, 2697, 8101, 706));
        allPlayers.add(new Player("Austin Reaves", 15, 2191, 597, 577, 207));
        allPlayers.add(new Player("Rui Hachimura", 28, 3358, 497, 1492, 281));
        allPlayers.add(new Player("D'Angelo Russell", 1, 10731, 3362, 2038, 591));
        allPlayers.add(new Player("Jarred Vanderbilt", 2, 2154, 461, 2225, 321));
        allPlayers.add(new Player("Gabe Vincent", 7, 2374, 768, 563, 319));
        allPlayers.add(new Player("Max Christie", 10, 326, 68, 176, 106));
        allPlayers.add(new Player("Jaxson Hayes", 11, 2399, 213, 1297, 319));
        allPlayers.add(new Player("Christian Wood", 35, 5760, 681, 2901, 411));


        // ==================== SORTING TIM BERDASARKAN WINS ====================

        // Tampilkan data sebelum diurutkan
        teams.printTable("# Buatlah output dibawah ini dengan java programming language, diberikan data 3 tim NBA");

        // Reset counters dan urutkan menggunakan QuickSort
        SortUtils.resetCounters(); // Cuma reset buat sort tim
        long startTimeTeamSort = System.nanoTime();
        SortUtils.quickSortTeams(teams, 0, teams.size - 1);
        long elapsedTimeTeamSort = System.nanoTime() - startTimeTeamSort;

        // Tampilkan data setelah diurutkan
        System.out.println("**Urutkan team berdasarkan jumlah kemenangan menggunakan quicksort**");
        System.out.println();
        System.out.println("---");
        System.out.println();
        teams.printTable("## Diurutkan Berdasarkan Jumlah Kemenangan");

        // ==================== TAMPILKAN SEMUA PEMAIN (30 DATA) ====================

        // Tampilkan semua pemain (BELUM DIURUTKAN)
        System.out.println("# SEMUA PEMAIN DARI 3 TIM (BELUM DIURUTKAN)");
        System.out.println();
        allPlayers.printAllPlayersCombined();

        // ==================== SORTING SEMUA PEMAIN (MERGE SORT) ====================

        // Buat salinan list untuk Merge Sort (karena list akan dimodifikasi)
        PlayerLinkedList allPlayersMergeSort = allPlayers.copy();
        
        SortUtils.resetCounters(); // Reset buat Merge Sort
        long startTimeMerge = System.nanoTime();
        SortUtils.mergeSortPlayers(allPlayersMergeSort, 0, allPlayersMergeSort.size - 1);
        long elapsedTimeMerge = System.nanoTime() - startTimeMerge;

        // !! SIMPAN HASIL MERGE SORT !!
        int mergeRecursive = SortUtils.mergeSortRecursiveCount;
        int mergeCompare = SortUtils.mergeComparisonCount;

        System.out.println("# SEMUA PEMAIN DIURUTKAN BERDASARKAN PPG (MENGGUNAKAN MERGE SORT)");
        System.out.println();
        allPlayersMergeSort.printAllPlayersSortedByPPG("Merge Sort");
        System.out.println("\nElapsed Time is " + (elapsedTimeMerge / 1000000.0) + " msec");
        System.out.println();

        // ==================== SORTING SEMUA PEMAIN (QUICK SORT) ====================

        // Buat salinan list untuk Quick Sort (dari data asli, BUKAN data yg sudah di-sort)
        PlayerLinkedList allPlayersQuickSort = allPlayers.copy();

        SortUtils.resetCounters(); // Reset buat Quick Sort
        long startTimeQuick = System.nanoTime();
        SortUtils.quickSortPlayers(allPlayersQuickSort, 0, allPlayersQuickSort.size - 1);
        long elapsedTimeQuick = System.nanoTime() - startTimeQuick;

        // !! SIMPAN HASIL QUICK SORT !!
        int quickRecursive = SortUtils.quickSortRecursiveCount;
        int quickCompare = SortUtils.quickComparisonCount;
        int quickSwap = SortUtils.quickSwapCount;

        System.out.println("# SEMUA PEMAIN DIURUTKAN BERDASARKAN PPG (MENGGUNAKAN QUICK SORT)");
        System.out.println();
        allPlayersQuickSort.printAllPlayersSortedByPPG("Quick Sort");
        System.out.println("\nElapsed Time is " + (elapsedTimeQuick / 1000000.0) + " msec");
        System.out.println();

        // ==================== PENCARIAN PEMAIN ====================
        // Kita akan cari Jayson Tatum (PPG ~23.26)

        double targetPPG = 23.26; // Target: Jayson Tatum

        // Linear Search (Gunakan list 'allPlayers' yang masih acak/original)
        int[] linearSearchCount = {0};
        System.out.println("Mencari Pemain dengan PPG " + targetPPG + " Menggunakan Linear Search (Data Acak)");
        long startTimeLinear = System.nanoTime();
        // Gunakan 'allPlayers' (list asli yang acak)
        Player foundPlayerLinear = allPlayers.linearSearch(targetPPG, linearSearchCount);
        long elapsedTimeLinear = System.nanoTime() - startTimeLinear;

        if (foundPlayerLinear != null) {
            System.out.println("Ditemukan Pemain: " + foundPlayerLinear.playerName);
        } else {
            System.out.println("Pemain tidak ditemukan");
        }
        System.out.println("Elapsed Time is " + (elapsedTimeLinear / 1000000.0) + " msec");
        System.out.println();

        // Binary Search (Gunakan list yang sudah di-sort, misal 'allPlayersQuickSort')
        int[] binarySearchCount = {0};
        System.out.println("Mencari Pemain dengan PPG " + targetPPG + " Menggunakan Binary Search (Data Terurut)");
        long startTimeBinary = System.nanoTime();
        // Gunakan 'allPlayersQuickSort' (list yang sudah terurut)
        Player foundPlayerBinary = allPlayersQuickSort.binarySearch(targetPPG, binarySearchCount);
        long elapsedTimeBinary = System.nanoTime() - startTimeBinary;

        if (foundPlayerBinary != null) {
            System.out.println("Ditemukan Pemain: " + foundPlayerBinary.playerName);
        } else {
            System.out.println("Pemain tidak ditemukan");
        }
        System.out.println("Elapsed Time is " + (elapsedTimeBinary / 1000000.0) + " msec");
        System.out.println();

        // ==================== PENCARIAN KANDIDAT MVP ====================
        // Kita gunakan list yang sudah di-sort, misal 'allPlayersQuickSort'

        double minPPG = 23.3; // Target MVP (sedikit di atas Tatum)

        System.out.println("# MENCARI KANDIDAT MVP BERDASARKAN PPG ≥ " + minPPG);
        System.out.println();

        long startTimeMVPSearch = System.nanoTime();
        // Gunakan 'allPlayersQuickSort' (list yang sudah terurut)
        PlayerLinkedList mvpCandidates = allPlayersQuickSort.findMVPCandidates(minPPG);
        long elapsedTimeMVPSearch = System.nanoTime() - startTimeMVPSearch;

        mvpCandidates.printMVPCandidates();
        System.out.println("Elapsed Time is " + (elapsedTimeMVPSearch / 1000000.0) + " msec");
        System.out.println();

        // ==================== ANALISIS KOMPLEKSITAS ====================
        
        // Panggil fungsi printAnalysisResults yang sudah di-FIX
        SortUtils.printAnalysisResults(
                elapsedTimeMerge / 1000000.0, mergeRecursive, mergeCompare, // Data Merge Sort
                elapsedTimeQuick / 1000000.0, quickRecursive, quickCompare, quickSwap, // Data Quick Sort
                elapsedTimeLinear / 1000000.0, linearSearchCount[0], // Data Linear
                elapsedTimeBinary / 1000000.0, binarySearchCount[0], // Data Binary
                elapsedTimeMVPSearch / 1000000.0 // Data MVP
        );
    }
}