package com.example.hockey.discovery.service;

import com.example.hockey.discovery.model.Player;
import com.example.hockey.discovery.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class PlayerService {
    private final PlayerRepository repo;

    public PlayerService(PlayerRepository repo) {
        this.repo = repo;
    }

    public Flux<Player> findAll() { 
        return repo.findAll(); 
    }

    public Mono<Player> findById(String id) { 
        return repo.findById(id); 
    }

    // You can adjust these depending on your repository methods
    public Flux<Player> findByFirstName(String firstName) { 
        return repo.findByFirstName(firstName); 
    }

    public Flux<Player> findByLastName(String lastName) { 
        return repo.findByLastName(lastName); 
    }

    public Flux<Player> findByTeamId(String teamId) { 
        return repo.findByTeamId(teamId); 
    }

    public Mono<Player> save(Player player) { 
        return repo.save(player); 
    }

    public Mono<Player> update(String id, Player player) {
        return repo.findById(id)
                .flatMap(existing -> {
                    existing.setFirstName(player.getFirstName());
                    existing.setLastName(player.getLastName());
                    existing.setPosition(player.getPosition());
                    existing.setJerseyNumber(player.getJerseyNumber());
                    existing.setAge(player.getAge());
                    existing.setTeamId(player.getTeamId());
                    return repo.save(existing);
                });
    }

    public Mono<Void> deleteById(String id) { 
        return repo.deleteById(id); 
    }
}
