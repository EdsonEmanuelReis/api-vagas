package com.vagasTI.Service;

import com.vagasTI.Model.Recrutador;
import com.vagasTI.Repository.RecrutadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service

public class RecrutadorService {
    private final RecrutadorRepository recrutadorRepository;

    public boolean registrarRecrutador (Recrutador recrutador){
        if (recrutador.getId ()<=0) return false;
        if (recrutador.getNome().isBlank ())return false;
        if (recrutador.getIdade () <= 18) return false;
        if (recrutador.getEmail().isBlank ()) return false;
        if (recrutador.getCpf ().isBlank ())return false;
        if (recrutador.getTelefone().isBlank()) return false;
        if (recrutador.getCep ().isBlank()) return false;
        if (recrutadorRepository.existsById (recrutador.getId ())) { return false; }

        recrutadorRepository.save(recrutador);
        return true;
    }

    public boolean deletarRecrutador (int idRecrutador){
        if (idRecrutador<=0) return false;
        if (!recrutadorRepository.existsById(idRecrutador)) return false;
        recrutadorRepository.deleteById(idRecrutador);
        return true;
    }

    public Recrutador buscarRecrutadorService(int idRecrutador) {
        return recrutadorRepository.findById(idRecrutador).orElse(null);
    }


    public boolean atualizarRecrutadorService (int idRecrutador, Recrutador atualizado){
        if (idRecrutador <= 0) return false;
        if (!recrutadorRepository.existsById(idRecrutador)) return false;
        atualizado.setId(idRecrutador);
        recrutadorRepository.save(atualizado);
        return true;
    }

    public List<Recrutador> listarRecrutador (){
        return recrutadorRepository.findAll();
    }
}
