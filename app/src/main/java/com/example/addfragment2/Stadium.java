package com.example.addfragment2;

public class Stadium {
    private String teamname;
    private String stadiumname;
    private String stadiumlocation;
    private int stadiumcapacity;

    // 🔹 Constructor فاضي ضروري لـ Firestore
    public Stadium() {
    }

    // 🔹 Constructor العادي
    public Stadium(String teamname, String stadiumname, String stadiumlocation, int stadiumcapacity) {
        this.teamname = teamname;
        this.stadiumname = stadiumname;
        this.stadiumlocation = stadiumlocation;
        this.stadiumcapacity = stadiumcapacity;
    }

    // Getters and Setters
    public String getTeamname() { return teamname; }
    public void setTeamname(String teamname) { this.teamname = teamname; }

    public String getStadiumname() { return stadiumname; }
    public void setStadiumname(String stadiumname) { this.stadiumname = stadiumname; }

    public String getStadiumlocation() { return stadiumlocation; }
    public void setStadiumlocation(String stadiumlocation) { this.stadiumlocation = stadiumlocation; }

    public int getStadiumcapacity() { return stadiumcapacity; }
    public void setStadiumcapacity(int stadiumcapacity) { this.stadiumcapacity = stadiumcapacity; }
}
