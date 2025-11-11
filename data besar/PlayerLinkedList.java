/**
 * Single Linked List untuk Player (Versi Mini)
 * Hanya berisi method yang dibutuhkan.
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
     * Mengambil player pada index tertentu (OPERASI LAMBAT O(n))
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
     * Mengubah player pada index tertentu (OPERASI LAMBAT O(n))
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
     * Membuat salinan linked list
     */
    public PlayerLinkedList copy() {
        PlayerLinkedList newList = new PlayerLinkedList();
        PlayerNode current = head;
        while (current != null) {
            // Kita harus copy object Playernya juga biar aman
            // Tapi untuk kasus ini, data asli tidak diubah, jadi tidak masalah
            newList.add(current.data); 
            current = current.next;
        }
        return newList;
    }
    
    /**
     * Cetak semua pemain gabungan (Unsorted)
     */
    public void printAllPlayersCombined() {
        System.out.println("PLAYER NAME             JERSEY #    PPG    APG    RPG");
        System.out.println("------------------------------------------------------");
        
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
        System.out.println("PLAYER NAME             JERSEY #    PPG    APG    RPG");
        System.out.println("------------------------------------------------------");
        
        PlayerNode current = head;
        while (current != null) {
            Player player = current.data;
            System.out.printf("%-23s %-11d %-6.1f %-6.1f %-6.1f\n",
                player.playerName, player.jersey, player.ppg, player.apg, player.rpg);
            current = current.next;
        }
    }
}