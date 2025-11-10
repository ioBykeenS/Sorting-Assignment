/**
 * Class untuk merepresentasikan data Pemain NBA
 */
public class Player {
    String playerName;
    int jersey;
    double ppg; // Points Per Game
    double apg; // Assists Per Game
    double rpg; // Rebounds Per Game
    
    public Player(String playerName, int jersey, double totalPoints, double totalAssists, double totalRebounds, int totalGames) {
        this.playerName = playerName;
        this.jersey = jersey;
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