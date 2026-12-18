package dev.stevenxu.nflstats.dto;

import dev.stevenxu.nflstats.entity.Game;

public record GameResponse (String gameId, int season, int week, String homeTeam, String awayTeam, Game.SeasonType seasonType){
    public static GameResponse from(Game game){
        return new GameResponse(game.getGameId(), game.getSeason(), game.getWeek(), game.getHomeTeam().getAbbreviation(), game.getAwayTeam().getAbbreviation(), game.getSeasonType());
    }
}
