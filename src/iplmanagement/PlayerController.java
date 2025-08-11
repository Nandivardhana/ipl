package iplmanagement;

import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players;
    private PlayerView view;

    public PlayerController(PlayerView view) {
        this.players = new ArrayList<>();
        this.view = view;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void updatePlayerStats(int id, int runs, int wickets) {
        for (Player p : players) {
            if (p.getId() == id) {
                p.setRuns(runs);
                p.setWickets(wickets);
                break;
            }
        }
    }

    public void displayAllPlayers() {
        view.displayAllPlayers(players);
    }

    public void displayTopScorer() {
        Player top = players.stream()
                .max((p1, p2) -> Integer.compare(p1.getRuns(), p2.getRuns()))
                .orElse(null);
        if (top != null) {
            System.out.println("Top Scorer:");
            view.displayPlayer(top);
        }
    }

    public void displayTopWicketTaker() {
        Player top = players.stream()
                .max((p1, p2) -> Integer.compare(p1.getWickets(), p2.getWickets()))
                .orElse(null);
        if (top != null) {
            System.out.println("Top Wicket Taker:");
            view.displayPlayer(top);
        }
    }
}
