package com.vagasTI.Service;

import com.vagasTI.Model.Vaga;
import com.vagasTI.Repository.VagasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor

public class VagasService {
    private final VagasRepository vagasRepository;

    public boolean salvarVagas (Vaga vaga){
        if (vaga.getId()<=0) return false;
        if (vaga.getArea().isBlank ()) return false;
        if (vaga.getTecnologia().isBlank ()) return false;
        if (vaga.getDesc ().isBlank ()) return false;
        if (vaga.getCnpj ().isBlank ()) return false;
        if (vaga.getCepVaga().isBlank ()) return false;
        if (vaga.getQuantVagas()<=0) return false;
        if (vaga.getIdRecrutador()<=0) return false;

        vagasRepository.salvarVaga(vaga);
        return true;
    }

    public Vaga buscarVagas (int idVaga){
        return vagasRepository.buscarVagas(idVaga);
    }

    public boolean deletarVagas (int idVaga){
        if (vagasRepository.buscarVagas(idVaga) == null) return false;
        return vagasRepository.deletarVagas(idVaga);
    }

    public boolean atualizarVagas (int idVagas, Vaga atualizado){
        if (idVagas <= 0) return false;
        if (vagasRepository.buscarVagas(idVagas) == null) return false;
        return vagasRepository.atualizarVagas(idVagas, atualizado);
    }

    public ArrayList <Vaga> listarVaga (){
        return vagasRepository.listarVagas();
    }

    public boolean aprovarVaga (int idVaga){
        if (vagasRepository.buscarVagas(idVaga) == null) return false;
        return vagasRepository.aprovarVaga(idVaga);
    }

    public ArrayList<Vaga> buscarPorArea(String area) {
        if (area.isBlank()) return new ArrayList<>();
        return vagasRepository.buscarPorArea(area);
    }

    public ArrayList<Vaga> buscarPorTecnologia(String tecnologia) {
        if (tecnologia.isBlank()) return new ArrayList<>();
        return vagasRepository.buscarPorTecnologia(tecnologia);
    }

}
