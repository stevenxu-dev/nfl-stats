package dev.stevenxu.nflstats.entity.stats;

import jakarta.persistence.Embeddable;

@Embeddable
public class RushingStats {
    private int carries;
    private int rushingYards;
    private int rushingTds;
    private int rushingFumbles;
    private int rushingFumblesLost;

    protected RushingStats(){}

    public RushingStats(int carries, int rushingYards, int rushingTds, int rushingFumbles, int rushingFumblesLost){
        this.carries = carries;
        this.rushingYards = rushingYards;
        this.rushingTds = rushingTds;
        this.rushingFumbles = rushingFumbles;
        this.rushingFumblesLost = rushingFumblesLost;
    }

    public int getCarries() {
        return carries;
    }

    public int getRushingYards() {
        return rushingYards;
    }

    public int getRushingTds() {
        return rushingTds;
    }

    public int getRushingFumbles() {
        return rushingFumbles;
    }

    public int getRushingFumblesLost() {
        return rushingFumblesLost;
    }
}
