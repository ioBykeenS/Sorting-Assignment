/**
 * Program utama (Versi Mini) untuk menganalisis data pemain NBA
 * Menggunakan Bubble Sort dan Insertion Sort
 */
public class NbaSortMini {

    public static void main(String[] args) {
        // ==================== INISIALISASI DATA (30 PEMAIN) ====================

        PlayerLinkedList allPlayers = new PlayerLinkedList();

        // Boston Celtics (Data dari file asli, total games ditambahkan)
        allPlayers.add(new Player("Jayson Tatum", 0, 11953, 1851, 3862, 513));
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


        // ==================== TAMPILKAN SEMUA PEMAIN (BELUM DIURUTKAN) ====================
        System.out.println("# SEMUA PEMAIN DARI 3 TIM (BELUM DIURUTKAN)");
        System.out.println();
        allPlayers.printAllPlayersCombined();


        // ==================== SORTING SEMUA PEMAIN (BUBBLE SORT) ====================
        
        // Buat salinan list untuk Bubble Sort
        PlayerLinkedList allPlayersBubble = allPlayers.copy();
        
        System.out.println("# MENJALANKAN BUBBLE SORT...");
        long startTimeBubble = System.nanoTime();
        SortUtilsMini.bubbleSortPlayers(allPlayersBubble);
        long elapsedTimeBubble = System.nanoTime() - startTimeBubble;

        System.out.println();
        allPlayersBubble.printAllPlayersSortedByPPG("Bubble Sort");
        System.out.println("\nElapsed Time (Bubble Sort): " + (elapsedTimeBubble / 1000000.0) + " msec");
        System.out.println();


        // ==================== SORTING SEMUA PEMAIN (INSERTION SORT) ====================

        // Buat salinan list untuk Insertion Sort (dari data asli)
        PlayerLinkedList allPlayersInsertion = allPlayers.copy();
        
        System.out.println("# MENJALANKAN INSERTION SORT...");
        long startTimeInsertion = System.nanoTime();
        SortUtilsMini.insertionSortPlayers(allPlayersInsertion);
        long elapsedTimeInsertion = System.nanoTime() - startTimeInsertion;
        
        System.out.println();
        allPlayersInsertion.printAllPlayersSortedByPPG("Insertion Sort");
        System.out.println("\nElapsed Time (Insertion Sort): " + (elapsedTimeInsertion / 1000000.0) + " msec");
        System.out.println();
    }
}