package com.vagasTI.Service;

import com.vagasTI.Model.Candidato;
import com.vagasTI.Repository.CandidatoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;


@Service
@RequiredArgsConstructor

public class CandidatoService {
    private final CandidatoRepository candidatoRepository;

    public boolean registrarCandidato (Candidato candidato){
        if (candidato.getId ()<=0) return false;
        if (candidato.getNome().isBlank ())return false;
        if (candidato.getIdade () <= 16) return false;
        if (candidato.getEmail().isBlank ()) return false;
        if (candidato.getCpf ().isBlank ())return false;
        if (candidato.getTelefone().isBlank()) return false;
        if (candidato.getCep ().isBlank()) return false;
        if (candidatoRepository.buscarCandidato (candidato.getId ()) != null) { return false; }

        candidatoRepository.salvarCandidato(candidato);
        return true;
    }

    public boolean deletarCandidato (int id){
        if (id<=0) return false;
        return candidatoRepository.deletarCandidato(id);
    }

    public Candidato buscarCandidatoService(int id) {
        return candidatoRepository.buscarCandidato(id);
    }

    public boolean atualizarCandidatoService (int idCandidato, Candidato atualizado){
        if (idCandidato <= 0) return false;
        if (candidatoRepository.buscarCandidato(idCandidato) == null) return false;
        return candidatoRepository.atualizarCandidato(idCandidato, atualizado);

    }

    public ArrayList<Candidato> listarCandidato (){
        return candidatoRepository.listarCandidato();
    }
    
    }
