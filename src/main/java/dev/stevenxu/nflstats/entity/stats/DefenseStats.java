package dev.stevenxu.nflstats.entity.stats;

import jakarta.persistence.Embeddable;

@Embeddable
public class DefenseStats {
    private int tacklesSolo;
    private int tackleAssists;
    private int tacklesForLoss;
    private int qbHits;
    private double sacks;
    private int fumblesForced;
    private int fumbleRecoveries;
    private int fumbleRecoveryYards;
    private int interceptions;
    private int interceptionYards;
    private int passesDefended;
    private int defensiveTds;
    private int safeties;

    protected DefenseStats(){}

    public DefenseStats(int tacklesSolo, int tackleAssists, int tacklesForLoss, int qbHits, double sacks, int fumblesForced,
                        int fumbleRecoveries, int fumbleRecoveryYards, int interceptions, int interceptionYards, int passesDefended,
                        int defensiveTds, int safeties){
        this.tacklesSolo = tacklesSolo;
        this.tackleAssists = tackleAssists;
        this.tacklesForLoss = tacklesForLoss;
        this.qbHits = qbHits;
        this.sacks = sacks;
        this.fumblesForced = fumblesForced;
        this.fumbleRecoveries = fumbleRecoveries;
        this.fumbleRecoveryYards = fumbleRecoveryYards;
        this.interceptions = interceptions;
        this.interceptionYards = interceptionYards;
        this.passesDefended = passesDefended;
        this.defensiveTds = defensiveTds;
        this.safeties = safeties;
    }

    public int getTacklesSolo() {
        return tacklesSolo;
    }

    public int getTackleAssists() {
        return tackleAssists;
    }

    public int getTacklesForLoss() {
        return tacklesForLoss;
    }

    public int getQbHits() {
        return qbHits;
    }

    public double getSacks() {
        return sacks;
    }

    public int getFumblesForced() {
        return fumblesForced;
    }

    public int getFumbleRecoveries() {
        return fumbleRecoveries;
    }

    public int getFumbleRecoveryYards() {
        return fumbleRecoveryYards;
    }

    public int getInterceptions() {
        return interceptions;
    }

    public int getInterceptionYards() {
        return interceptionYards;
    }

    public int getPassesDefended() {
        return passesDefended;
    }

    public int getDefensiveTds() {
        return defensiveTds;
    }

    public int getSafeties() {
        return safeties;
    }
}
