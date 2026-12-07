package com.casestudy.cricket;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LeagueDaoImpl implements LeagueDao {

    @Override
    public List<Player> getPlayersByTeam(List<Player> pList, long teamId) {
        List<Player> result = new ArrayList<>();
        for (Player p : pList) {
            if (p.getTeam().getId() == teamId) {
                result.add(p);
            }
        }
        return result;
    }

    @Override
    public Map<Long, List<Player>> groupPlayersByTeam(List<Team> tList, List<Player> pList) {
        Map<Long, List<Player>> map = new LinkedHashMap<>();
        // Every team gets an entry, so a team with no players maps to an empty list
        for (Team t : tList) {
            map.put(t.getId(), getPlayersByTeam(pList, t.getId()));
        }
        return map;
    }

    @Override
    public Map<String, Integer> totalRunsByTeam(List<Team> tList, List<Player> pList) {
        Map<String, Integer> totals = new LinkedHashMap<>();
        for (Team t : tList) {
            int sum = 0;
            for (Player p : getPlayersByTeam(pList, t.getId())) {
                sum += p.getRuns();
            }
            totals.put(t.getName(), sum);
        }
        return totals;
    }

    @Override
    public Player getTopScorer(List<Player> pList) {
        Player top = null;
        for (Player p : pList) {
            if (top == null || p.getRuns() > top.getRuns()) {
                top = p;
            }
        }
        return top;
    }

    @Override
    public String getWinningTeam(Map<String, Integer> totals) {
        String winner = null;
        int max = Integer.MIN_VALUE;
        for (String name : totals.keySet()) {
            if (totals.get(name) > max) {
                max = totals.get(name);
                winner = name;
            }
        }
        return winner;
    }
}
