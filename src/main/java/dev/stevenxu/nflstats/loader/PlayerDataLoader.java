package dev.stevenxu.nflstats.loader;

import dev.stevenxu.nflstats.entity.Player;
import dev.stevenxu.nflstats.repository.PlayerRepository;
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
import java.util.*;

@Component
@Order(3)
public class PlayerDataLoader implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(PlayerDataLoader.class);
    private final PlayerRepository playerRepository;
    public PlayerDataLoader(PlayerRepository playerRepository){
        this.playerRepository = playerRepository;
    }
    @Override
    public void run(String... args) throws Exception {
        long existing = playerRepository.count();
        if (existing > 0){
            log.info("Players already loaded ({} rows), skipping import.", existing);
            return;
        }
        log.info("Players table empty, starting import.");
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();
        Map<String, Player> playersById = new HashMap<>();
        try(Reader reader = new InputStreamReader(
                new ClassPathResource("data/stats_player_week_2025.csv").getInputStream(), StandardCharsets.UTF_8);
            CSVParser parser = format.parse(reader);){
            for (CSVRecord record: parser){
                String playerId = record.get("player_id");
                if (playersById.containsKey(playerId)){
                    continue;
                }
                String playerName = record.get("player_name");
                String playerDisplayName = record.get("player_display_name");
                String position = record.get("position");
                String headshotUrl = record.get("headshot_url");
                String group = emptyToNull(record.get("position_group"));
                Player.PositionGroup positionGroup = group == null ? null : Player.PositionGroup.valueOf(group);
                Player player = new Player(playerId, playerName, playerDisplayName, emptyToNull(position), positionGroup, emptyToNull(headshotUrl));
                playersById.put(playerId, player);
            }
        }
        playerRepository.saveAll(playersById.values());
        log.info("Imported {} players", playersById.size());
    }

    private String emptyToNull(String value) {
        // return null if value is empty, otherwise return value
        return value.isEmpty() ? null : value;
    }
}
