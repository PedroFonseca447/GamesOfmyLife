package com.football.footballgameslife.api.response;

import java.util.Date;

public record GameResponseDTO(
        String id,
         String homeTeamName,
                 String awayTeamName,
                 String score,
                 String stadiumName,
                 Date dateGame,
                 String tournamentName
) {
}
