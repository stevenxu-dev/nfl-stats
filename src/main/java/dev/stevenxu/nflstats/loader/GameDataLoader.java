package dev.stevenxu.nflstats.loader;

import dev.stevenxu.nflstats.entity.Game;
import dev.stevenxu.nflstats.entity.Team;
import dev.stevenxu.nflstats.repository.GameRepository;
import dev.stevenxu.nflstats.repository.TeamRepository;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Component
@Order(2)
public class GameDataLoader implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(GameDataLoader.class);
    private final GameRepository gameRepository;
    private final TeamRepository teamRepository;


    public GameDataLoader(GameRepository gameRepository, TeamRepository teamRepository) {
        this.gameRepository = gameRepository;
        this.teamRepository = teamRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        long existing = gameRepository.count();
        if (existing > 0){
            log.info("Games already loaded ({} rows), skipping import.", existing);
            return;
        }

        log.info("Games table empty, starting import.");
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();
        Map<String, Team> teamsByAbbr = new HashMap<>();
        Map<String, Game> gamesById = new HashMap<>();
        for (Team team: teamRepository.findAll()){
            teamsByAbbr.put(team.getAbbreviation(), team);
        }
        try(Reader reader = new InputStreamReader(
                new ClassPathResource("data/stats_player_week_2025.csv").getInputStream(), StandardCharsets.UTF_8);
            CSVParser parser = format.parse(reader);){
            for (CSVRecord record: parser){
                String gameId = record.get("game_id");
                if (gamesById.containsKey(gameId)) {
                    continue;
                }
                Team homeTeam = teamsByAbbr.get(gameId.split("_")[3]);
                Team awayTeam = teamsByAbbr.get(gameId.split("_")[2]);
                Game game = new Game(gameId, Integer.parseInt(record.get("season")), Integer.parseInt(record.get("week")), homeTeam, awayTeam, Game.SeasonType.valueOf(record.get("season_type")));
                gamesById.put(gameId, game);
            }
        }
        gameRepository.saveAll(gamesById.values());
        log.info("Imported {} games", gamesById.size());
    }
}
