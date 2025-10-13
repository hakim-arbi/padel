package com.sesame.padel.service;
import com.sesame.padel.api.exchange.PlayerExchange;
import com.sesame.padel.domain.Player;
import com.sesame.padel.repository.PlayerRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PlayerService {
  private static final Logger log = LoggerFactory.getLogger(PlayerService.class);
  private final PlayerRepository playerRepository;

  public List<PlayerExchange> findAll() {
    log.debug("Find all players");
    return playerRepository.findAll().stream().map(this::toExchange).collect(Collectors.toList());
  }

  public PlayerExchange findById(Long id) {
    return playerRepository.findById(id).map(this::toExchange)
      .orElseThrow(() -> new EntityNotFoundException("Player " + id + " not found"));
  }

  public PlayerExchange create(PlayerExchange playerExchange) {
    Player saved = playerRepository.save(toEntity(playerExchange));
    log.info("Created player id={}", saved.getId());
    return toExchange(saved);
  }

  public PlayerExchange update(Long id, PlayerExchange dto) {
    Player player = playerRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Player " + id + " not found"));
    player.setName(dto.getName());
    player.setRanking(dto.getRanking());
    Player saved = playerRepository.save(player);
    log.info("Updated player id={}", id);
    return toExchange(saved);
  }

  public void delete(Long id) {
    playerRepository.deleteById(id);
    log.warn("Deleted player id={}", id);
  }

  private PlayerExchange toExchange(Player player) {
    return PlayerExchange.builder().id(player.getId()).name(player.getName()).email(player.getEmail()).ranking(player.getRanking()).build();
  }
  private Player toEntity(PlayerExchange playerExchange) {
    return Player.builder().id(playerExchange.getId()).name(playerExchange.getName()).email(playerExchange.getEmail()).ranking(playerExchange.getRanking()).build();
  }
}
