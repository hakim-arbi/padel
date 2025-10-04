package com.sesame.padel.api;

import com.sesame.padel.api.exchange.PlayerExchange;
import com.sesame.padel.service.PlayerService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/players")
@AllArgsConstructor
public class PlayerController {
  private final PlayerService service;

  @GetMapping
  public List<PlayerExchange> all() { return service.findAll(); }

  @GetMapping("/{id}")
  public PlayerExchange one(@PathVariable Long id) { return service.findById(id); }

  @PostMapping
  public ResponseEntity<PlayerExchange> create(@Validated @RequestBody PlayerExchange playerExchange) {
    return ResponseEntity.ok(service.create(playerExchange));
  }

  @PutMapping("/{id}")
  public PlayerExchange update(@PathVariable Long id, @Validated @RequestBody PlayerExchange playerExchange) {
    return service.update(id, playerExchange);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
