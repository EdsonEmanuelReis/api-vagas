package com.vagasTI.Service;

import com.vagasTI.Model.Candidato;
import com.vagasTI.Repository.CandidatoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidatoService {

    private final CandidatoRepository candidatoRepository;

    public boolean registrarCandidato(Candidato candidato) {
        if (candidato.getId() <= 0) return false;
        if (candidato.getNome().isBlank()) return false;
        if (candidato.getIdade() <= 16) return false;
        if (candidato.getEmail().isBlank()) return false;
        if (candidato.getCpf().isBlank()) return false;
        if (candidato.getTelefone().isBlank()) return false;
        if (candidato.getCep().isBlank()) return false;
        if (candidatoRepository.existsById(candidato.getId())) return false;

        candidatoRepository.save(candidato);
        return true;
    }

    public boolean deletarCandidato(int idCandidato) {
        if (idCandidato <= 0) return false;
        if (!candidatoRepository.existsById(idCandidato)) return false;
        candidatoRepository.deleteById(idCandidato);
        return true;
    }

    public Candidato buscarCandidatoService(int idCandidato) {
        return candidatoRepository.findById(idCandidato).orElse(null);
    }

    public boolean atualizarCandidatoService(int idCandidato, Candidato atualizado) {
        if (idCandidato <= 0) return false;
        if (!candidatoRepository.existsById(idCandidato)) return false;
        atualizado.setId(idCandidato);
        candidatoRepository.save(atualizado);
        return true;
    }

    public List<Candidato> listarCandidato() {
        return candidatoRepository.findAll();
    }
}