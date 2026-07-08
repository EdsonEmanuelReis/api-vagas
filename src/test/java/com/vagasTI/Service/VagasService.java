package com.vagasTI.Service;

import com.vagasTI.Model.Vaga;
import com.vagasTI.Repository.VagasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class VagasService {
    private final VagasRepository vagasRepository;

    public boolean salvarVagas (Vaga vaga){
        if (vaga.getId()<=0) return false;
        if (vaga.getArea().isBlank ()) return false;
        if (vaga.getTecnologia().isBlank ()) return false;
        if (vaga.getDescricao().isBlank()) return false;
        if (vaga.getCnpj ().isBlank ()) return false;
        if (vaga.getCepVaga().isBlank ()) return false;
        if (vaga.getQuantVagas()<=0) return false;
        if (vaga.getIdRecrutador()<=0) return false;

        vagasRepository.save(vaga);
        return true;
    }

    public boolean deletarVagas (int idVaga){
        if (idVaga <=0) return false;
        if (vagasRepository.existsById(idVaga)) return false;
        vagasRepository.deleteById(idVaga);
        return true;
    }

    public Vaga buscarVagas (int idVaga){
        return vagasRepository.findById(idVaga).orElse(null);
    }

    public boolean atualizarVagas (int idVagas, Vaga atualizado){
        if (idVagas <= 0) return false;
        if (vagasRepository.existsById(idVagas)) return false;
        vagasRepository.save(atualizado);
        return true;
    }

    public List <Vaga> listarVaga (){
        return vagasRepository.findAll();
    }

    public boolean aprovarVaga(int idVaga) {
        if (!vagasRepository.existsById(idVaga)) return false;
        Vaga vaga = vagasRepository.findById(idVaga).orElseThrow();
        vaga.setAprovada(true);
        vagasRepository.save(vaga);
        return true;
    }

    public List<Vaga> buscarPorArea(String area) {
        if (area.isBlank()) return new ArrayList<>();
        return vagasRepository.findByArea(area);
    }

    public List<Vaga> buscarPorTecnologia(String tecnologia) {
        if (tecnologia.isBlank()) return new ArrayList<>();
        return vagasRepository.findByTecnologia(tecnologia);
    }
}
