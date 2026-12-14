package org.rosterleague.common;

public class MatchDetails {
    private final String homeTeamName;
    private final String awayTeamName;
    private final int homeScore;
    private final int awayScore;

    public MatchDetails(String homeTeamName, String awayTeamName, int homeScore, int awayScore) {
        this.homeTeamName = homeTeamName;
        this.awayTeamName = awayTeamName;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
    }

    public String getHomeTeamName() {
        return homeTeamName;
    }

    public String getAwayTeamName() {
        return awayTeamName;
    }

    public int getHomeScore() {
        return homeScore;
    }

    public int getAwayScore() {
        return awayScore;
    }

    @Override
    public String toString() {
        return homeTeamName + " " + homeScore + " - " + awayScore + " " + awayTeamName;
    }
}
