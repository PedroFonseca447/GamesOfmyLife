package com.football.footballgameslife.api.converter;


import com.football.footballgameslife.api.request.GameRequestDTO;
import com.football.footballgameslife.infraestructure.entity.GameEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.rmi.server.UID;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.UUID;


@Component
@RequiredArgsConstructor
public class GameConverter {

        public GameEntity paraGameEntity(GameRequestDTO gameDTO) {
            return GameEntity.builder()
                    .id(UUID.randomUUID().toString())
                    .homeTeamName(gameDTO.getHomeTeamName())
                    .awayTeamName(gameDTO.getAwayTeamName())
                    .dateGame(gameDTO.getDateGame()
                            .toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate())
                    .score(gameDTO.getScore())
                    .stadiumName(gameDTO.getStadiumName())
                    .tournamentName(gameDTO.getTournamentName())
                    .build();
        }
}
