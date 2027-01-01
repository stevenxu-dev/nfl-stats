package dev.stevenxu.nflstats.entity.stats;

import jakarta.persistence.Embeddable;

@Embeddable
public class KickingStats {
    private int fgMade;
    private int fgAttempts;
    private Integer fgLong;
    private int patMade;
    private int patAttempts;

    protected KickingStats(){}

    public KickingStats(int fgMade, int fgAttempts, Integer fgLong, int patMade, int patAttempts){
        this.fgMade = fgMade;
        this.fgAttempts = fgAttempts;
        this.fgLong = fgLong;
        this.patMade = patMade;
        this.patAttempts = patAttempts;
    }

    public int getFgMade() {
        return fgMade;
    }

    public int getFgAttempts() {
        return fgAttempts;
    }

    public Integer getFgLong() {
        return fgLong;
    }

    public int getPatMade() {
        return patMade;
    }

    public int getPatAttempts() {
        return patAttempts;
    }
}
