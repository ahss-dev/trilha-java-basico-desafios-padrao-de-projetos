package com.desafio_combustiveis.posto_combustivel.service;

import com.desafio_combustiveis.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import com.desafio_combustiveis.posto_combustivel.infrastructure.entities.TiposDeCombustivel;
import com.desafio_combustiveis.posto_combustivel.infrastructure.repositories.BombaDeCombustivelRepository;
import com.desafio_combustiveis.posto_combustivel.infrastructure.repositories.TipoDeCombustivelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TiposDeCombustivelService {

    private final TipoDeCombustivelRepository tipoDeCombustivelRepository;

    public void criar(TiposDeCombustivel tiposDeCombustivel){
        tipoDeCombustivelRepository.save(tiposDeCombustivel);
    }

    public TiposDeCombustivel buscarTiposDeCombustivelPorId (Integer id){
        return tipoDeCombustivelRepository.findById(id).orElseThrow(() ->
                new NullPointerException("Tipo de combústivel não encontrada pelo id" + id));

    }

    public List<TiposDeCombustivel> buscarTiposDeCombustivel(){
        return tipoDeCombustivelRepository.findAll();
    }
    @Transactional
    public void deletarTipoDeCombustivel(Integer id){
        tipoDeCombustivelRepository.deleteById(id);
    }

    public void alterarTipoDeCombustivel (Integer id, TiposDeCombustivel tiposDeCombustivel){
        TiposDeCombustivel tipo = buscarTiposDeCombustivelPorId(id);
        tiposDeCombustivel.setId(tipo.getId());
        tipoDeCombustivelRepository.save(tiposDeCombustivel);
    }
}
