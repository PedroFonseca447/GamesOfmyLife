package com.football.footballgameslife.api;


import com.football.footballgameslife.api.request.GameRequestDTO;
import com.football.footballgameslife.api.response.GameResponseDTO;
import com.football.footballgameslife.business.GameService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/games")
@RequiredArgsConstructor
public class GameController {



    private final GameService gameService;

        @PostMapping
    public ResponseEntity<GameResponseDTO> gravaJogosDoUsuario(@RequestBody GameRequestDTO gameRequestDTO) {
            return ResponseEntity.ok(gameService.gravarJogos(gameRequestDTO));
    }
        @GetMapping
    public ResponseEntity<GameResponseDTO> buscaPartidaPeloMandante(@RequestParam ("homeTeamName") String homeTeamName) {
            return ResponseEntity.ok(gameService.buscaJogosPeloMandante(homeTeamName));
    }

}
