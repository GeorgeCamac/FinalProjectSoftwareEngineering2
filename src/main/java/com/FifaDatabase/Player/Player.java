package com.FifaDatabase.Player;

public class Player {
    private long id;
    private String name;
    private String team;
    private String position;
    private int rating;

    public Player(long id, String name, String team, String position, int rating) {
        this.id = id;
        this.name = name;
        this.team = team;
        this.position = position;
        this.rating = rating;
    }

    
    public long getId() { return id; }
    public String getName() { return name; }
    public String getTeam() { return team; }
    public String getPosition() { return position; }
    public int getRating() { return rating; }

    public void setId(long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setTeam(String team) { this.team = team; }
    public void setPosition(String position) { this.position = position; }
    public void setRating(int rating) { this.rating = rating; }
}