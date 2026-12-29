package dev.stevenxu.nflstats.service;

import dev.stevenxu.nflstats.dto.PlayerResponse;
import dev.stevenxu.nflstats.repository.PlayerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PlayerService {
    private final PlayerRepository playerRepository;
    public PlayerService(PlayerRepository playerRepository){
        this.playerRepository = playerRepository;
    }
    public PlayerResponse getPlayerById(String playerId){
        return PlayerResponse.from(playerRepository.findById(playerId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Player not found: " + playerId)));
    }

    public Page<PlayerResponse> searchPlayers(String name, Pageable pageable){
        return playerRepository.findByDisplayNameContainingIgnoreCase(name, pageable).map(PlayerResponse::from);
    }
}
