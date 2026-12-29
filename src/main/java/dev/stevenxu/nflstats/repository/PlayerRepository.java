package dev.stevenxu.nflstats.repository;

import dev.stevenxu.nflstats.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, String> {
}
