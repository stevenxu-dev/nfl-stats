package dev.stevenxu.nflstats.dto;

import dev.stevenxu.nflstats.entity.Player;

import java.util.Optional;

public record PlayerResponse (String playerId, String name, String displayName, String position,
                              Player.PositionGroup positionGroup, String headshotUrl) {
    public static PlayerResponse from(Player player){
        return new PlayerResponse(player.getPlayerId(), player.getName(), player.getDisplayName(), player.getPosition(), player.getPositionGroup(), player.getHeadshotUrl());
    }
}
