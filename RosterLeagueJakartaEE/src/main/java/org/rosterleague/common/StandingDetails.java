package org.rosterleague.common;

public class StandingDetails {
    private final String teamName;
    private int played;
    private int points;

    public StandingDetails(String teamName) {
        this.teamName = teamName;
    }

    public void addMatch(int matchPoints) {
        played++;
        points += matchPoints;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getPlayed() {
        return played;
    }

    public int getPoints() {
        return points;
    }

    @Override
    public String toString() {
        return teamName + ", played: " + played + ", points: " + points;
    }
}
