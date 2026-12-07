package com.casestudy.cricket;

import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        LeagueRepository repo = new LeagueRepository();
        List<Team> tList = repo.getTeams();
        List<Player> pList = repo.getPlayers();
        LeagueDao dao = new LeagueDaoImpl();
        System.out.println("=== 1. Players by team id ===");
        Map<Long, List<Player>> grouped = dao.groupPlayersByTeam(tList, pList);
        for (Long teamId : grouped.keySet()) {
            System.out.println("Team " + teamId + " -> " + grouped.get(teamId));
        }
        System.out.println("\n=== 2. Total runs by team ===");
        Map<String, Integer> totals = dao.totalRunsByTeam(tList, pList);
        for (String name : totals.keySet()) {
            System.out.println(name + " : " + totals.get(name));
        }
        System.out.println("\n=== 3. Top scorer of the league ===");
        Player top = dao.getTopScorer(pList);
        System.out.println(top);
        System.out.println("\n=== 4. Winning team ===");
        String winner = dao.getWinningTeam(totals);
        System.out.println(winner + " (" + totals.get(winner) + " runs)");
        System.out.println("\n=== 5. Teams with no players ===");
        for (Team t : tList) {
            if (grouped.get(t.getId()).isEmpty()) {
                System.out.println(t.getName());
            }
        }
        System.out.println("\n=== 6. Top scorer of each team ===");
        for (Team t : tList) {
            List<Player> teamPlayers = grouped.get(t.getId());
            if (teamPlayers.isEmpty()) {
                System.out.println(t.getName() + " : no players");
            } else {
                Player best = dao.getTopScorer(teamPlayers);
                System.out.println(t.getName() + " : " + best.getName() + " (" + best.getRuns() + ")");
            }
        }
    }
}
