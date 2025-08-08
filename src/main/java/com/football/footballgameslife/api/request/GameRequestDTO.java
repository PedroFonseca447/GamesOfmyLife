package com.football.footballgameslife.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.*;

import java.util.Date;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode

public class GameRequestDTO {

    @JsonProperty(required = true)
    private String homeTeamName;
    private String awayTeamName;
    private String score;
    private String stadiumName;
    private Date dateGame;
    private String tournamentName;



}
