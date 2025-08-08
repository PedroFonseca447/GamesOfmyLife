package com.football.footballgameslife.infraestructure.entity;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.Date;

@Document(collection = "jogos_entity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameEntity {
    @Id
    private String id;
    private String homeTeamName;
    private String awayTeamName;
    private String score;
    private String stadiumName;
    private LocalDate dateGame;
    private String tournamentName;



}
