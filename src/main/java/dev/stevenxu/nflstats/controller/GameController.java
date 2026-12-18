package dev.stevenxu.nflstats.controller;

import dev.stevenxu.nflstats.dto.GameResponse;
import dev.stevenxu.nflstats.service.GameService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public List<GameResponse> getGamesBySeasonAndWeek(@RequestParam int season, @RequestParam int week){
        return gameService.getGamesBySeasonAndWeek(season, week);
    }
}
