package dev.stevenxu.nflstats.entity.stats;

import jakarta.persistence.Embeddable;

@Embeddable
public class PuntingStats {
    private int punts;
    private int puntYards;
    private int puntsInside20;

    protected PuntingStats(){}

    public PuntingStats(int punts, int puntYards, int puntsInside20){
        this.punts = punts;
        this.puntYards = puntYards;
        this.puntsInside20 = puntsInside20;
    }


    public int getPunts() {
        return punts;
    }

    public int getPuntYards() {
        return puntYards;
    }

    public int getPuntsInside20() {
        return puntsInside20;
    }
}
