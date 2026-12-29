package dev.stevenxu.nflstats.controller;

import dev.stevenxu.nflstats.dto.PlayerResponse;
import dev.stevenxu.nflstats.service.PlayerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/players")
public class PlayerController {
    private final PlayerService playerService;
    public PlayerController(PlayerService playerService){
        this.playerService = playerService;
    }

    @GetMapping("/{playerId}")
    public PlayerResponse getPlayerByPlayerId(@PathVariable String playerId){
        return playerService.getPlayerById(playerId);
    }

    @GetMapping
    public Page<PlayerResponse> searchPlayers(@RequestParam String name, @PageableDefault(sort = "displayName") Pageable pageable){
        return playerService.searchPlayers(name, pageable);
    }
}
