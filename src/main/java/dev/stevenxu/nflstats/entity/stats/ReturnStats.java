package dev.stevenxu.nflstats.entity.stats;

import jakarta.persistence.Embeddable;

@Embeddable
public class ReturnStats {
    private int kickReturns;
    private int kickReturnYards;
    private int puntReturns;
    private int puntReturnYards;
    private int specialTeamTds;

    protected ReturnStats(){}

    public ReturnStats(int kickReturns, int kickReturnYards, int puntReturns, int puntReturnYards, int specialTeamTds){
        this.kickReturns = kickReturns;
        this.kickReturnYards = kickReturnYards;
        this.puntReturns = puntReturns;
        this.puntReturnYards = puntReturnYards;
        this.specialTeamTds = specialTeamTds;
    }


    public int getKickReturns() {
        return kickReturns;
    }

    public int getKickReturnYards() {
        return kickReturnYards;
    }

    public int getPuntReturns() {
        return puntReturns;
    }

    public int getPuntReturnYards() {
        return puntReturnYards;
    }

    public int getSpecialTeamTds() {
        return specialTeamTds;
    }
}
