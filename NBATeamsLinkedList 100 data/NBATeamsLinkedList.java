/**
 * Program utama untuk menganalisis data tim dan pemain NBA
 * menggunakan Single Linked List dengan algoritma sorting dan searching
 *
 * VERSI 100 DATA (10 TIM)
 */
public class NBATeamsLinkedList {

    public static void main(String[] args) {
        // ==================== INISIALISASI DATA (10 TIM, 100 PEMAIN) ====================

        // Data 10 tim NBA
        TeamLinkedList teams = new TeamLinkedList();
        teams.add(new Team("Milwaukee Bucks", 82, 49, 33, 9760, 3640, 2173));
        teams.add(new Team("Phoenix Suns", 82, 49, 33, 9448, 3616, 2222));
        teams.add(new Team("Dallas Mavericks", 82, 50, 32, 9668, 3501, 2107));
        teams.add(new Team("Philadelphia 76ers", 82, 47, 35, 9413, 3526, 2041));
        teams.add(new Team("Miami Heat", 82, 46, 36, 9028, 3480, 2115));
        teams.add(new Team("New York Knicks", 82, 50, 32, 9250, 3715, 2017));
        teams.add(new Team("Chicago Bulls", 82, 39, 43, 9210, 3567, 2050));
        teams.add(new Team("Los Angeles Clippers", 82, 51, 31, 9479, 3526, 2107));
        teams.add(new Team("Minnesota Timberwolves", 82, 56, 26, 9266, 3575, 2173));
        teams.add(new Team("Cleveland Cavaliers", 82, 48, 34, 9258, 3550, 2296));
        // (Bisa tambahkan 5 tim sisanya jika ingin 150 data)


        // Data 100 pemain dari 10 tim
        PlayerLinkedList allPlayers = new PlayerLinkedList();

        // Milwaukee Bucks
        allPlayers.add(new Player("Giannis Antetokounmpo", 34, 18596, 3753, 7837, 792));
        allPlayers.add(new Player("Damian Lillard", 0, 21102, 5451, 3450, 842));
        allPlayers.add(new Player("Khris Middleton", 22, 13735, 2969, 3959, 747));
        allPlayers.add(new Player("Brook Lopez", 11, 15509, 1279, 5323, 1018));
        allPlayers.add(new Player("Bobby Portis", 9, 7806, 868, 4423, 584));
        allPlayers.add(new Player("Pat Connaughton", 24, 3218, 770, 1899, 498));
        allPlayers.add(new Player("Malik Beasley", 5, 5717, 831, 1515, 513));
        allPlayers.add(new Player("Jae Crowder", 99, 7120, 1259, 3726, 841));
        allPlayers.add(new Player("MarJon Beauchamp", 3, 626, 122, 287, 128));
        allPlayers.add(new Player("Andre Jackson Jr.", 44, 140, 55, 92, 57));

        // Phoenix Suns
        allPlayers.add(new Player("Devin Booker", 1, 15723, 3039, 2908, 621));
        allPlayers.add(new Player("Kevin Durant", 35, 28920, 4390, 7558, 1061));
        allPlayers.add(new Player("Bradley Beal", 3, 15998, 3218, 3086, 739));
        allPlayers.add(new Player("Jusuf Nurkic", 20, 6110, 1162, 4591, 521));
        allPlayers.add(new Player("Grayson Allen", 8, 3622, 692, 1021, 355));
        allPlayers.add(new Player("Royce O'Neale", 0, 3131, 1475, 2589, 526));
        allPlayers.add(new Player("Eric Gordon", 10, 13117, 2185, 2307, 886));
        allPlayers.add(new Player("Drew Eubanks", 14, 1878, 252, 1373, 348));
        allPlayers.add(new Player("Nassir Little", 25, 1221, 127, 597, 217));
        allPlayers.add(new Player("Bol Bol", 11, 882, 105, 523, 154));

        // Dallas Mavericks
        allPlayers.add(new Player("Luka Doncic", 77, 11470, 3317, 3487, 400));
        allPlayers.add(new Player("Kyrie Irving", 11, 17523, 3968, 2697, 706));
        allPlayers.add(new Player("P.J. Washington", 25, 4875, 874, 2197, 378));
        allPlayers.add(new Player("Daniel Gafford", 21, 2378, 196, 1563, 319));
        allPlayers.add(new Player("Dereck Lively II", 2, 721, 93, 565, 82));
        allPlayers.add(new Player("Derrick Jones Jr.", 55, 2981, 375, 1512, 426));
        allPlayers.add(new Player("Tim Hardaway Jr.", 10, 11843, 1493, 2459, 735));
        allPlayers.add(new Player("Josh Green", 8, 1515, 283, 517, 201));
        allPlayers.add(new Player("Maxi Kleber", 42, 3501, 545, 2342, 429));
        allPlayers.add(new Player("Dante Exum", 0, 1696, 528, 518, 347));

        // Philadelphia 76ers
        allPlayers.add(new Player("Joel Embiid", 21, 12971, 1699, 5219, 433));
        allPlayers.add(new Player("Tyrese Maxey", 0, 5553, 1139, 873, 290));
        allPlayers.add(new Player("Tobias Harris", 12, 14316, 1993, 5029, 843));
        allPlayers.add(new Player("Kelly Oubre Jr.", 9, 7027, 617, 2404, 557));
        allPlayers.add(new Player("De'Anthony Melton", 8, 2942, 909, 1121, 344));
        allPlayers.add(new Player("Nicolas Batum", 40, 10183, 3583, 5057, 995));
        allPlayers.add(new Player("Paul Reed", 44, 1341, 178, 1073, 219));
        allPlayers.add(new Player("Buddy Hield", 3, 11099, 1863, 2999, 632));
        allPlayers.add(new Player("Kyle Lowry", 7, 14981, 6967, 4423, 1115));
        allPlayers.add(new Player("Mo Bamba", 5, 2198, 199, 1715, 308));

        // Miami Heat
        allPlayers.add(new Player("Jimmy Butler", 22, 14457, 3942, 4484, 755));
        allPlayers.add(new Player("Bam Adebayo", 13, 7306, 1746, 4220, 482));
        allPlayers.add(new Player("Tyler Herro", 14, 5275, 1102, 1448, 292));
        allPlayers.add(new Player("Terry Rozier", 2, 8660, 2432, 2276, 580));
        allPlayers.add(new Player("Jaime Jaquez Jr.", 11, 1097, 196, 287, 75));
        allPlayers.add(new Player("Duncan Robinson", 55, 4124, 606, 1119, 368));
        allPlayers.add(new Player("Caleb Martin", 16, 2529, 442, 1184, 271));
        allPlayers.add(new Player("Nikola Jovic", 5, 410, 117, 235, 71));
        allPlayers.add(new Player("Kevin Love", 42, 14755, 2038, 9152, 928));
        allPlayers.add(new Player("Haywood Highsmith", 24, 650, 176, 401, 156));

        // New York Knicks
        allPlayers.add(new Player("Jalen Brunson", 11, 7965, 2736, 1756, 453));
        allPlayers.add(new Player("Julius Randle", 30, 12891, 2697, 6636, 631));
        allPlayers.add(new Player("OG Anunoby", 8, 4102, 608, 1726, 395));
        allPlayers.add(new Player("Donte DiVincenzo", 0, 3218, 936, 1547, 344));
        allPlayers.add(new Player("Josh Hart", 3, 4976, 1789, 3266, 509));
        allPlayers.add(new Player("Mitchell Robinson", 23, 2755, 219, 2731, 370));
        allPlayers.add(new Player("Isaiah Hartenstein", 55, 1928, 477, 1827, 317));
        allPlayers.add(new Player("Bojan Bogdanovic", 44, 11821, 1313, 2901, 731));
        allPlayers.add(new Player("Miles McBride", 2, 680, 191, 166, 170));
        allPlayers.add(new Player("Precious Achiuwa", 5, 2065, 174, 1421, 240));

        // Chicago Bulls
        allPlayers.add(new Player("DeMar DeRozan", 11, 23554, 4390, 4758, 1110));
        allPlayers.add(new Player("Zach LaVine", 8, 14120, 2465, 2686, 584));
        allPlayers.add(new Player("Nikola Vucevic", 9, 14811, 2640, 9460, 893));
        allPlayers.add(new Player("Coby White", 0, 5635, 1573, 1530, 328));
        allPlayers.add(new Player("Alex Caruso", 6, 2690, 1269, 1420, 363));
        allPlayers.add(new Player("Ayo Dosunmu", 12, 1954, 597, 638, 230));
        allPlayers.add(new Player("Patrick Williams", 44, 1856, 267, 804, 193));
        allPlayers.add(new Player("Andre Drummond", 3, 11050, 1109, 9993, 832));
        allPlayers.add(new Player("Jevon Carter", 5, 1845, 595, 663, 345));
        allPlayers.add(new Player("Torrey Craig", 13, 2814, 498, 1904, 471));

        // Los Angeles Clippers
        allPlayers.add(new Player("Kawhi Leonard", 2, 13313, 2125, 4124, 628));
        allPlayers.add(new Player("Paul George", 13, 17822, 3326, 5085, 848));
        allPlayers.add(new Player("James Harden", 1, 25885, 7626, 5857, 1072));
        allPlayers.add(new Player("Ivica Zubac", 40, 5012, 608, 4127, 509));
        allPlayers.add(new Player("Terance Mann", 14, 2519, 747, 1341, 335));
        allPlayers.add(new Player("Norman Powell", 24, 6867, 856, 1494, 496));
        allPlayers.add(new Player("Russell Westbrook", 0, 25301, 9450, 8312, 1162));
        allPlayers.add(new Player("Mason Plumlee", 44, 6387, 1600, 4833, 762));
        allPlayers.add(new Player("Amir Coffey", 7, 1243, 260, 442, 222));
        allPlayers.add(new Player("Bones Hyland", 5, 1855, 521, 461, 168));

        // Minnesota Timberwolves
        allPlayers.add(new Player("Anthony Edwards", 5, 7253, 1461, 1856, 299));
        allPlayers.add(new Player("Karl-Anthony Towns", 32, 13122, 1993, 6216, 573));
        allPlayers.add(new Player("Rudy Gobert", 27, 9897, 946, 8142, 719));
        allPlayers.add(new Player("Jaden McDaniels", 3, 2618, 439, 998, 271));
        allPlayers.add(new Player("Mike Conley", 10, 15444, 6109, 2991, 1109));
        allPlayers.add(new Player("Naz Reid", 11, 3381, 394, 1533, 315));
        allPlayers.add(new Player("Nickeil Alexander-Walker", 9, 2465, 663, 689, 257));
        allPlayers.add(new Player("Kyle Anderson", 1, 4216, 1785, 2748, 625));
        allPlayers.add(new Player("Monte Morris", 23, 4004, 1587, 874, 394));
        allPlayers.add(new Player("Jordan McLaughlin", 6, 959, 563, 278, 222));

        // Cleveland Cavaliers
        allPlayers.add(new Player("Donovan Mitchell", 45, 12753, 2498, 2378, 513));
        allPlayers.add(new Player("Darius Garland", 10, 5849, 1989, 816, 307));
        allPlayers.add(new Player("Evan Mobley", 4, 3350, 581, 1854, 215));
        allPlayers.add(new Player("Jarrett Allen", 31, 6989, 873, 5644, 479));
        allPlayers.add(new Player("Max Strus", 1, 2649, 487, 866, 273));
        allPlayers.add(new Player("Caris LeVert", 3, 7378, 1969, 1932, 495));
        allPlayers.add(new Player("Isaac Okoro", 35, 2038, 381, 694, 245));
        allPlayers.add(new Player("Georges Niang", 20, 3380, 442, 1269, 452));
        allPlayers.add(new Player("Dean Wade", 32, 1289, 198, 779, 219));
        allPlayers.add(new Player("Sam Merrill", 5, 513, 91, 116, 107));


        // ==================== SORTING TIM BERDASARKAN WINS ====================

        // Tampilkan data sebelum diurutkan
        teams.printTable("# Buatlah output dibawah ini dengan java programming language, diberikan data 10 tim NBA");

        // Reset counters dan urutkan menggunakan QuickSort
        SortUtils.resetCounters();
        long startTimeTeamSort = System.nanoTime();
        SortUtils.quickSortTeams(teams, 0, teams.size - 1);
        long elapsedTimeTeamSort = System.nanoTime() - startTimeTeamSort;

        // Tampilkan data setelah diurutkan
        System.out.println("**Urutkan team berdasarkan jumlah kemenangan menggunakan quicksort**");
        System.out.println();
        System.out.println("---");
        System.out.println();
        teams.printTable("## Diurutkan Berdasarkan Jumlah Kemenangan");

        // ==================== BAGIAN KODE PER TIM (DIHAPUS) ====================
        // Bagian Tampilkan Pemain Per Tim (Unsorted) DIHAPUS
        // Bagian Sorting Pemain Per Tim (Merge Sort) DIHAPUS
        // Bagian Gabungkan Semua Pemain DIHAPUS
        // Karena kita sudah punya `allPlayers` (100 data)

        // ==================== TAMPILKAN SEMUA PEMAIN (100 DATA) ====================

        // Tampilkan semua pemain (BELUM DIURUTKAN)
        System.out.println("# SEMUA PEMAIN DARI 10 TIM (BELUM DIURUTKAN)");
        System.out.println();
        allPlayers.printAllPlayersCombined();

        // ==================== SORTING SEMUA PEMAIN (MERGE SORT) ====================

        // Buat salinan list untuk Merge Sort (karena list akan dimodifikasi)
        PlayerLinkedList allPlayersMergeSort = allPlayers.copy();

SortUtils.resetCounters(); // Reset buat Merge Sort
long startTimeMerge = System.nanoTime();
SortUtils.mergeSortPlayers(allPlayersMergeSort, 0, allPlayersMergeSort.size - 1);
long elapsedTimeMerge = System.nanoTime() - startTimeMerge;

// !! TAMBAHKAN INI: SIMPAN HASIL MERGE SORT !!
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

// !! TAMBAHKAN INI: SIMPAN HASIL QUICK SORT !!
        int quickRecursive = SortUtils.quickSortRecursiveCount;
        int quickCompare = SortUtils.quickComparisonCount;
        int quickSwap = SortUtils.quickSwapCount;

        System.out.println("# SEMUA PEMAIN DIURUTKAN BERDASARKAN PPG (MENGGUNAKAN QUICK SORT)");
        System.out.println();
        allPlayersQuickSort.printAllPlayersSortedByPPG("Quick Sort");
        System.out.println("\nElapsed Time is " + (elapsedTimeQuick / 1000000.0) + " msec");
        System.out.println();

        // ==================== PENCARIAN PEMAIN ====================
        // Kita akan cari pemain dari 100 data. Misalnya, Luka Doncic (PPG ~28.675)

        double targetPPG = 28.675; // Target: Luka Doncic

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

        double minPPG = 23.3; // Target MVP sama seperti modul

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
        // Catatan: Counters (Recursive, Comparison, Swap) untuk Merge dan Quick
        // akan di-reset oleh SortUtils.resetCounters() sebelum setiap pemanggilan sort.
        // Analisis di bawah ini akan mengambil counters dari EKSEKUSI QUICK SORT TERAKHIR.

         SortUtils.printAnalysisResults(
        elapsedTimeMerge / 1000000.0, mergeRecursive, mergeCompare, // Data Merge Sort
        elapsedTimeQuick / 1000000.0, quickRecursive, quickCompare, quickSwap, // Data Quick Sort
        elapsedTimeLinear / 1000000.0, linearSearchCount[0], // Data Linear
        elapsedTimeBinary / 1000000.0, binarySearchCount[0], // Data Binary
        elapsedTimeMVPSearch / 1000000.0 // Data MVP
        );
    }
}