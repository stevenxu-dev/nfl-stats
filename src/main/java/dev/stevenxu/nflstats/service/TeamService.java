package dev.stevenxu.nflstats.service;

import dev.stevenxu.nflstats.dto.TeamResponse;
import dev.stevenxu.nflstats.entity.Team;
import dev.stevenxu.nflstats.repository.TeamRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class TeamService {
    private final TeamRepository teamRepository;

    public TeamService(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    public List<TeamResponse> getAllTeams(){
        List<TeamResponse> teamResponses = new ArrayList<>();
        for(Team team: teamRepository.findAll()){
            teamResponses.add(TeamResponse.from(team));
        }
        return teamResponses;
    }

    public TeamResponse getTeamByAbbreviation(String abbreviation){
        Team team = teamRepository.findById(abbreviation.toUpperCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Team not found: " + abbreviation));
        return TeamResponse.from(team);
    }
}
