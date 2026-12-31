package dev.stevenxu.nflstats.entity.stats;

import jakarta.persistence.Embeddable;

@Embeddable
public class PassingStats {
    private int completions;
    private int attempts;
    private int passingYards;
    private int passingTds;
    private int passingInterceptions;
    private int sacksTaken;
    private int sackYardsLost;
    private int sackFumbles;
    private int sackFumblesLost;

    protected PassingStats(){}

    public PassingStats(int completions, int attempts, int passingYards, int passingTds, int passingInterceptions,
                        int sacksTaken, int sackYardsLost, int sackFumbles, int sackFumblesLost){
        this.completions = completions;
        this.attempts = attempts;
        this.passingYards = passingYards;
        this.passingTds = passingTds;
        this.passingInterceptions = passingInterceptions;
        this.sacksTaken = sacksTaken;
        this.sackYardsLost = sackYardsLost;
        this.sackFumbles = sackFumbles;
        this.sackFumblesLost = sackFumblesLost;
    }

    public int getCompletions() {
        return completions;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getPassingYards() {
        return passingYards;
    }

    public int getPassingTds() {
        return passingTds;
    }

    public int getPassingInterceptions() {
        return passingInterceptions;
    }

    public int getSacksTaken() {
        return sacksTaken;
    }

    public int getSackYardsLost() {
        return sackYardsLost;
    }

    public int getSackFumbles() {
        return sackFumbles;
    }

    public int getSackFumblesLost() {
        return sackFumblesLost;
    }
}
