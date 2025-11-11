/**
 * Class untuk merepPlayerLinkedListresentasikan data Pemain NBA
 * (Sama seperti file aslinya)
 */
public class Player {
    String playerName;
    int jersey;
    double ppg; // Points Per Game
    double apg; // Assists Per Game
    double rpg; // Rebounds Per Game
    
    // Constructor ini udah di-fix dari file asli lu, 
    // file asli lu gak punya totalGames, jadi gue asumsi PPG-nya udah bener
    // Gue pake constructor dari NBATeamsLinkedList.java
    public Player(String playerName, int jersey, double totalPoints, double totalAssists, double totalRebounds, int totalGames) {
        this.playerName = playerName;
        this.jersey = jersey;
        // Hitung PPG, APG, RPG berdasarkan total games
        // Data di main class lu aneh, misal Tatum 11953 points / 513 games = 23.3 PPG
        // Jadi gue ikutin logika itu.
        this.ppg = totalPoints / totalGames; 
        this.apg = totalAssists / totalGames;
        this.rpg = totalRebounds / totalGames;
    }
    
    @Override
    public String toString() {
        return String.format("%-23s | Jersey: %-3d | PPG: %-6.1f | APG: %-6.1f | RPG: %-6.1f",
                playerName, jersey, ppg, apg, rpg);
    }
}