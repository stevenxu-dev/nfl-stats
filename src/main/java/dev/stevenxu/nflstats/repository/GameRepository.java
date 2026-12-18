package dev.stevenxu.nflstats.repository;

import dev.stevenxu.nflstats.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GameRepository extends JpaRepository<Game, String> {
    List<Game> findBySeasonAndWeek(int season, int week);
}
