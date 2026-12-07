package com.casestudy.cricket;

import java.util.ArrayList;
import java.util.List;

public class LeagueRepository {

    // Teams are created once so every Player points to the same Team object
    private final List<Team> teams = new ArrayList<>();

    public LeagueRepository() {
        teams.add(new Team(1, "Mumbai Strikers"));
        teams.add(new Team(2, "Chennai Kings"));
        teams.add(new Team(3, "Bengaluru Blasters"));
        teams.add(new Team(4, "Delhi Dynamos")); // no players on purpose
    }

    public List<Team> getTeams() {
        return teams;
    }

    public List<Player> getPlayers() {
        Team mumbai = teams.get(0);
        Team chennai = teams.get(1);
        Team bengaluru = teams.get(2);

        List<Player> players = new ArrayList<>();
        players.add(new Player(1, "Rohan", 420, mumbai));
        players.add(new Player(2, "Aman", 310, mumbai));
        players.add(new Player(3, "Vikram", 530, chennai));
        players.add(new Player(4, "Sanjay", 290, chennai));
        players.add(new Player(5, "Farhan", 610, bengaluru));
        players.add(new Player(6, "Dev", 180, bengaluru));
        players.add(new Player(7, "Nikhil", 240, mumbai));
        return players;
    }
}
