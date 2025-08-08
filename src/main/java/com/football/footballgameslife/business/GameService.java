package com.football.footballgameslife.business;

import com.football.footballgameslife.api.converter.GameConverter;
import com.football.footballgameslife.api.converter.GameMapper;
import com.football.footballgameslife.api.request.GameRequestDTO;
import com.football.footballgameslife.api.response.GameResponseDTO;
import com.football.footballgameslife.infraestructure.entity.GameEntity;
import com.football.footballgameslife.infraestructure.exceptions.BusinessException;
import com.football.footballgameslife.infraestructure.repository.GameRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static org.springframework.util.Assert.notNull;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameMapper gameMapper;
    private final GameRepository gameRepository;
    private final GameConverter gameConverter;



    public GameEntity salvaJogo(GameEntity gameEntity) {
        return gameRepository.save(gameEntity);
    }

    public GameResponseDTO gravarJogos(GameRequestDTO gameRequestDTO) {
        try {
            notNull(gameRequestDTO, "Os dados da partida são obrigatórios");
            GameEntity gameEntity = salvaJogo(gameConverter.paraGameEntity(gameRequestDTO));
            return gameMapper.paraGameResponseDTO(gameEntity);
        } catch (Exception e) {
            throw new BusinessException("Erro ao salvar a partida");
        }
    }


    public GameResponseDTO buscaJogosPeloMandante(String homeTeam) {

        try{
            GameEntity entity = gameRepository.findGameByHomeTeamName(homeTeam);
            notNull(entity, "jogo nao encontrado com esse mandandte");

            return gameMapper.paraGameResponseDTO(entity);
        }catch (Exception e){
            throw new BusinessException("Erro ao buscar as partidas desse time",e);
        }

    }

}
