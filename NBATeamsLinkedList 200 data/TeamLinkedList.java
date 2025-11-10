/**
 * Single Linked List untuk Team dengan operasi CRUD
 */
public class TeamLinkedList {
    
    // Node untuk Team Linked List
    static class TeamNode {
        Team data;
        TeamNode next;
        
        TeamNode(Team data) {
            this.data = data;
            this.next = null;
        }
    }
    
    TeamNode head;
    int size;
    
    public TeamLinkedList() {
        this.head = null;
        this.size = 0;
    }
    
    /**
     * Menambahkan team baru ke akhir linked list
     */
    public void add(Team team) {
        TeamNode newNode = new TeamNode(team);
        if (head == null) {
            head = newNode;
        } else {
            TeamNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
    
    /**
     * Mengambil team pada index tertentu
     */
    public Team get(int index) {
        if (index < 0 || index >= size) return null;
        TeamNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }
    
    /**
     * Mengubah team pada index tertentu
     */
    public void set(int index, Team team) {
        if (index < 0 || index >= size) return;
        TeamNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        current.data = team;
    }
    
    /**
     * Konversi linked list ke array
     */
    public Team[] toArray() {
        Team[] array = new Team[size];
        TeamNode current = head;
        int i = 0;
        while (current != null) {
            array[i++] = current.data;
            current = current.next;
        }
        return array;
    }
    
    /**
     * Cetak tabel tim
     */
    public void printTable(String title) {
        System.out.println(title);
        System.out.println();
        System.out.println("| TEAM NAME                 | GP   | W    | L    | PPG   | APG   | RPG  |");
        System.out.println("|---------------------------|------|------|------|-------|-------|------|");
        
        TeamNode current = head;
        while (current != null) {
            Team team = current.data;
            System.out.printf("| %-25s | %-4d | %-4d | %-4d | %-5.2f | %-5.2f | %-5.2f|\n",
                team.teamName, team.gp, team.w, team.l, team.ppg, team.apg, team.rpg);
            current = current.next;
        }
        System.out.println();
    }
}