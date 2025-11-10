/**
 * Class untuk merepresentasikan data Tim NBA
 */
public class Team {
    String teamName;
    int gp; // Games Played
    int w;  // Wins
    int l;  // Losses
    double ppg; // Points Per Game
    double apg; // Assists Per Game
    double rpg; // Rebounds Per Game
    
    public Team(String teamName, int gp, int w, int l, double totalPoints, double totalAssists, double totalRebounds) {
        this.teamName = teamName;
        this.gp = gp;
        this.w = w;
        this.l = l;
        this.ppg = totalPoints / gp;
        this.apg = totalAssists / gp;
        this.rpg = totalRebounds / gp;
    }
    
    @Override
    public String toString() {
        return String.format("%-25s | GP: %-4d | W: %-4d | L: %-4d | PPG: %-5.2f | APG: %-5.2f | RPG: %-5.2f",
                teamName, gp, w, l, ppg, apg, rpg);
    }
}