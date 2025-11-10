/**
 * Single Linked List untuk Player dengan operasi CRUD dan pencarian
 */
public class PlayerLinkedList {
    
    // Node untuk Player Linked List
    static class PlayerNode {
        Player data;
        PlayerNode next;
        
        PlayerNode(Player data) {
            this.data = data;
            this.next = null;
        }
    }
    
    PlayerNode head;
    int size;
    
    public PlayerLinkedList() {
        this.head = null;
        this.size = 0;
    }
    
    /**
     * Menambahkan player baru ke akhir linked list
     */
    public void add(Player player) {
        PlayerNode newNode = new PlayerNode(player);
        if (head == null) {
            head = newNode;
        } else {
            PlayerNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
    
    /**
     * Mengambil player pada index tertentu
     */
    public Player get(int index) {
        if (index < 0 || index >= size) return null;
        PlayerNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }
    
    /**
     * Mengubah player pada index tertentu
     */
    public void set(int index, Player player) {
        if (index < 0 || index >= size) return;
        PlayerNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        current.data = player;
    }
    
    /**
     * Konversi linked list ke array
     */
    public Player[] toArray() {
        Player[] array = new Player[size];
        PlayerNode current = head;
        int i = 0;
        while (current != null) {
            array[i++] = current.data;
            current = current.next;
        }
        return array;
    }
    
    /**
     * Membuat salinan linked list
     */
    public PlayerLinkedList copy() {
        PlayerLinkedList newList = new PlayerLinkedList();
        PlayerNode current = head;
        while (current != null) {
            newList.add(current.data);
            current = current.next;
        }
        return newList;
    }
    
    /**
     * Linear Search untuk mencari pemain berdasarkan PPG dengan toleransi
     */
    public Player linearSearch(double targetPPG, int[] comparisonCount) {
        final double EPSILON = 0.05;
        PlayerNode current = head;
        
        while (current != null) {
            comparisonCount[0]++;
            if (Math.abs(current.data.ppg - targetPPG) < EPSILON) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    
    /**
     * Binary Search untuk mencari pemain berdasarkan PPG dengan toleransi
     * Catatan: List harus sudah terurut descending berdasarkan PPG
     */
    public Player binarySearch(double targetPPG, int[] comparisonCount) {
        final double EPSILON = 0.05;
        int left = 0;
        int right = size - 1;
        
        while (left <= right) {
            comparisonCount[0]++;
            int mid = left + (right - left) / 2;
            Player midPlayer = get(mid);
            
            if (Math.abs(midPlayer.ppg - targetPPG) < EPSILON) {
                return midPlayer;
            }
            
            if (midPlayer.ppg > targetPPG) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }
    
    /**
     * Mencari kandidat MVP dengan PPG >= threshold
     * Catatan: List harus sudah terurut descending berdasarkan PPG
     */
    public PlayerLinkedList findMVPCandidates(double minPPG) {
        final double EPSILON = 0.0001;
        PlayerLinkedList candidates = new PlayerLinkedList();
        
        PlayerNode current = head;
        while (current != null) {
            if (current.data.ppg >= minPPG - EPSILON) {
                candidates.add(current.data);
            } else {
                break; // Karena sudah terurut descending, bisa break
            }
            current = current.next;
        }
        
        return candidates;
    }
    
    /**
     * Cetak pemain dalam format unsorted
     */
    public void printPlayersUnsorted(Team team) {
        System.out.println(team.teamName);
        System.out.println("PLAYER NAME             JERSEY #    PPG    APG    RPG");
        System.out.println("-----------------------------------------------------");
        
        PlayerNode current = head;
        while (current != null) {
            Player player = current.data;
            System.out.printf("%-23s %-11d %-6.1f %-6.1f %-6.1f\n",
                player.playerName, player.jersey, player.ppg, player.apg, player.rpg);
            current = current.next;
        }
        System.out.println();
    }
    
    /**
     * Cetak pemain dalam format sorted (per tim)
     */
    public void printPlayersSortedByPPG(Team team) {
        System.out.println("## " + team.teamName);
        System.out.println("| PLAYER NAME           | JERSEY # | PPG   | APG  | RPG |");
        System.out.println("|-----------------------|----------|-------|------|-----|");
        
        PlayerNode current = head;
        while (current != null) {
            Player player = current.data;
            System.out.printf("| **%-19s** | %-8d | %-5.1f | %-4.1f | %-4.1f|\n",
                player.playerName, player.jersey, player.ppg, player.apg, player.rpg);
            current = current.next;
        }
        System.out.println();
    }
    
    /**
     * Cetak semua pemain gabungan
     */
    public void printAllPlayersCombined() {
        System.out.println("PLAYER NAME             JERSEY #    PPG    APG    RPG");
        System.out.println("---");
        
        PlayerNode current = head;
        while (current != null) {
            Player player = current.data;
            System.out.printf("%-23s %-11d %-6.1f %-6.1f %-6.1f\n",
                player.playerName, player.jersey, player.ppg, player.apg, player.rpg);
            current = current.next;
        }
        System.out.println();
    }
    
    /**
     * Cetak semua pemain sorted
     */
    public void printAllPlayersSortedByPPG(String sortType) {
        System.out.println("Semua Pemain Diurutkan Berdasarkan PPG (Points Per Game) Menggunakan " + sortType);
        System.out.println("PLAYER NAME    JERSEY #    PPG    APG    RPG");
        System.out.println("-------------------------------------------");
        
        PlayerNode current = head;
        while (current != null) {
            Player player = current.data;
            System.out.printf("%-15s %-11d %-6.1f %-6.1f %-6.1f\n",
                player.playerName, player.jersey, player.ppg, player.apg, player.rpg);
            current = current.next;
        }
    }
    
    /**
     * Cetak kandidat MVP
     */
    public void printMVPCandidates() {
        System.out.println("# Mencari Kandidat MVP berdasarkan PPG ≥ 23.3 PLAYER NAME");
        System.out.println();
        System.out.println("| PLAYER NAME    | JERSEY # | PPG   | APG  | RPG |");
        System.out.println("|----------------|----------|-------|------|-----|");
        
        PlayerNode current = head;
        while (current != null) {
            Player player = current.data;
            System.out.printf("| %-14s | %-8d | %-5.1f | %-4.1f | %-4.1f|\n",
                player.playerName, player.jersey, player.ppg, player.apg, player.rpg);
            current = current.next;
        }
        System.out.println();
    }
}