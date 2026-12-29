package dev.stevenxu.nflstats.entity;

import jakarta.persistence.*;

@Entity
@Table(name="player")
public class Player {

    @Id
    @Column(length = 15)
    private String playerId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String displayName;

    private String position;
    public enum PositionGroup{
        QB, RB, WR, TE, OL, DL, LB, DB, SPEC
    }

    @Enumerated(EnumType.STRING)
    private PositionGroup positionGroup;

    private String headshotUrl;

    protected Player(){ }
    public Player(String playerId, String name, String displayName,
                  String position, PositionGroup positionGroup, String headshotUrl){
        this.playerId = playerId;
        this.name = name;
        this.displayName = displayName;
        this.position = position;
        this.headshotUrl = headshotUrl;
        this.positionGroup = positionGroup;
    }

    public String getPlayerId(){
        return playerId;
    }

    public String getDisplayName(){
        return displayName;
    }

    public String getName(){
        return name;
    }

    public String getPosition(){
        return position;
    }

    public PositionGroup getPositionGroup(){
        return positionGroup;
    }

    public String getHeadshotUrl(){
        return headshotUrl;
    }
}
