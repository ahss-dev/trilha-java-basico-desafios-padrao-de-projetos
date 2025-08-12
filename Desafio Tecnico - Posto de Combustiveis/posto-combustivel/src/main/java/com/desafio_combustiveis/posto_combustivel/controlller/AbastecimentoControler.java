package com.desafio_combustiveis.posto_combustivel.controlller;

import com.desafio_combustiveis.posto_combustivel.infrastructure.entities.Abastecimento;
import com.desafio_combustiveis.posto_combustivel.service.AbastecimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/abastecimento")
public class AbastecimentoControler {

    private final AbastecimentoService abastecimentoService;
    @PostMapping
    public ResponseEntity<Void> abastecer(@RequestParam("quantidadeEmLitros") Long litros,
                                          @RequestParam("idBomba") Integer idBomba) {
        abastecimentoService.abastecer(idBomba, litros);
        return ResponseEntity.accepted().build();
    }
    @GetMapping
    public ResponseEntity<List<Abastecimento>> buscarAbastecimentos(){
        return ResponseEntity.ok(abastecimentoService.bucasAbastecimentos());
    }
}
