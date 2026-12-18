package dev.stevenxu.nflstats.service;

import dev.stevenxu.nflstats.dto.GameResponse;
import dev.stevenxu.nflstats.entity.Game;
import dev.stevenxu.nflstats.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GameService {
    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<GameResponse> getGamesBySeasonAndWeek(int season, int week){
        List<GameResponse> gameResponses = new ArrayList<>();
        for (Game game: gameRepository.findBySeasonAndWeek(season, week)){
            GameResponse gameResponse = GameResponse.from(game);
            gameResponses.add(gameResponse);
        }
        return gameResponses;
    }

}
