package dev.stevenxu.nflstats.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "game")
public class Game {
    @Id
    @Column(name = "game_id")
    private String gameId;
    @Column(nullable = false)
    private int season;
    @Column(nullable = false)
    private int week;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "home_team", nullable = false)
    private Team homeTeam;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "away_team", nullable = false)
    private Team awayTeam;

    public enum SeasonType{
        REG,
        POST
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeasonType seasonType;

    protected Game() { }

    public Game(String gameId, int season, int week, Team homeTeam, Team awayTeam, SeasonType seasonType){
        this.gameId = gameId;
        this.season = season;
        this.week = week;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.seasonType = seasonType;
    }

    public String getGameId(){
        return this.gameId;
    }

    public int getSeason(){
        return this.season;
    }

    public int getWeek(){
        return this.week;
    }

    public Team getHomeTeam(){
        return this.homeTeam;
    }

    public Team getAwayTeam(){
        return this.awayTeam;
    }

    public SeasonType getSeasonType(){
        return this.seasonType;
    }
}
