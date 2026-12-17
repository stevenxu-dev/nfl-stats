package dev.stevenxu.nflstats.loader;

import dev.stevenxu.nflstats.entity.Team;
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
import java.util.ArrayList;
import java.util.List;

@Component
@Order(1)
public class TeamDataLoader implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(TeamDataLoader.class);
    private final TeamRepository teamRepository;

    public TeamDataLoader(TeamRepository teamRepository){
        this.teamRepository = teamRepository;
    }

    @Override
    public void run(String... args) throws Exception{
        long existing = teamRepository.count();
        if (existing > 0){
            log.info("Teams already loaded ({} rows), skipping import.", existing);
            return;
        }
        log.info("Teams table empty, starting import.");
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();
        List<Team> teams = new ArrayList<>();
        try(Reader reader = new InputStreamReader(
                new ClassPathResource("data/teams.csv").getInputStream(),StandardCharsets.UTF_8);
            CSVParser parser = format.parse(reader);){
            for (CSVRecord record: parser){
                Team team = new Team(record.get("Abbreviation"), record.get("Name"), Team.Conference.valueOf(record.get("Conference")), Team.Division.valueOf(record.get("Division")));
                teams.add(team);
            }
        }
        teamRepository.saveAll(teams);
        log.info("Imported {} teams", teams.size());
    }
}
