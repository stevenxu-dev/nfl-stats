package dev.stevenxu.nflstats.dto;

import dev.stevenxu.nflstats.entity.Team;

public record TeamResponse(String abbreviation, String name, Team.Conference conference, Team.Division division) {
    public static TeamResponse from(Team team) {
        return new TeamResponse(team.getAbbreviation(), team.getName(), team.getConference(), team.getDivision());
    }
}

