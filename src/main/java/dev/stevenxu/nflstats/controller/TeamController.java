package dev.stevenxu.nflstats.controller;

import dev.stevenxu.nflstats.dto.TeamResponse;
import dev.stevenxu.nflstats.service.TeamService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamController {
    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping
    public List<TeamResponse> getAllTeams(){
        return teamService.getAllTeams();
    }

    @GetMapping("/{abbr}")
    public TeamResponse getTeamByAbbr(@PathVariable("abbr") String abbreviation){
        return teamService.getTeamByAbbreviation(abbreviation);
    }
}
