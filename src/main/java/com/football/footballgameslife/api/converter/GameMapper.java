package com.football.footballgameslife.api.converter;


import com.football.footballgameslife.api.response.GameResponseDTO;
import com.football.footballgameslife.infraestructure.entity.GameEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;



@Mapper(componentModel = "spring")
public interface GameMapper {

    @Mapping(target = "id", source = "game.id")
    @Mapping(target = "homeTeamName", source = "game.homeTeamName")
    @Mapping(target = "awayTeamName", source = "game.awayTeamName")
    @Mapping(target = "score", source = "game.score")
    @Mapping(target = "stadiumName", source = "game.stadiumName")
    @Mapping(target = "dateGame", source = "game.dateGame")
    @Mapping(target = "tournamentName", source = "game.tournamentName")
    GameResponseDTO paraGameResponseDTO(GameEntity game);

}
