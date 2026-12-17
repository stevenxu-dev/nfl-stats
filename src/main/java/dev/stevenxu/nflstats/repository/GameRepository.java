package dev.stevenxu.nflstats.repository;

import dev.stevenxu.nflstats.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, String> {
}
