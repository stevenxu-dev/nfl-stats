package dev.stevenxu.nflstats.entity.stats;

import jakarta.persistence.Embeddable;

@Embeddable
public class ReceivingStats {
    private int receptions;
    private int targets;
    private int receivingYards;
    private int receivingTds;
    private int receivingFumbles;
    private int receivingFumblesLost;

    protected ReceivingStats(){}

    public ReceivingStats(int receptions, int targets, int receivingYards, int receivingTds, int receivingFumbles, int receivingFumblesLost){
        this.receptions = receptions;
        this.targets = targets;
        this.receivingYards = receivingYards;
        this.receivingTds = receivingTds;
        this.receivingFumbles = receivingFumbles;
        this.receivingFumblesLost = receivingFumblesLost;
    }

    public int getReceptions() {
        return receptions;
    }

    public int getTargets() {
        return targets;
    }

    public int getReceivingYards() {
        return receivingYards;
    }

    public int getReceivingTds() {
        return receivingTds;
    }

    public int getReceivingFumbles() {
        return receivingFumbles;
    }

    public int getReceivingFumblesLost() {
        return receivingFumblesLost;
    }
}
