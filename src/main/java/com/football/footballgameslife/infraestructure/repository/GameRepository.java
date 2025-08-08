package com.football.footballgameslife.infraestructure.repository;

import com.football.footballgameslife.infraestructure.entity.GameEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GameRepository extends MongoRepository<GameEntity, Long> {

    GameEntity findGameByHomeTeamName(String nome);
}
