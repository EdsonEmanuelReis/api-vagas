package com.vagasTI.Repository;

import com.vagasTI.Model.Candidato;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;


@Repository
public class CandidatoRepository {

    final private static ArrayList<Candidato> Candidatos = new ArrayList<>();

    public void salvarCandidato (Candidato candidato){
        Candidatos.add (candidato);
    }

    public Candidato buscarCandidato(int idCandidato) {
        return Candidatos.stream()
                .filter(candidato -> candidato.getId() == idCandidato)
                .findFirst()
                .orElse(null);
    }

    public boolean deletarCandidato (int idCandidato){
       return Candidatos.removeIf(candidato -> candidato.getId() == idCandidato);
    }

    public boolean atualizarCandidato (int idCandidato, Candidato atualizado){
        for (int i = 0; i<Candidatos.size();i++){
            if (idCandidato == Candidatos.get(i).getId ()){
                Candidatos.set(i, atualizado);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Candidato> listarCandidato() {
        return new ArrayList<>(Candidatos);
    }
}
