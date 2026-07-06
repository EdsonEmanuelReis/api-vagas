package com.vagasTI.Repository;

import com.vagasTI.Model.Vaga;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Repository
public class VagasRepository {

    final private static ArrayList<Vaga> Vagas = new ArrayList<>();

    public void salvarVaga(Vaga vaga) {
        Vagas.add(vaga);
    }

    public Vaga buscarVagas(int idVaga) {
        return Vagas.stream()
                .filter(vaga -> vaga.getId() == idVaga)
                .findFirst()
                .orElse(null);
    }

    public ArrayList<Vaga> buscarPorArea(String area) {
        return Vagas.stream()
                .filter(vaga -> vaga.getArea().equalsIgnoreCase(area))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Vaga> buscarPorTecnologia(String tecnologia) {
        return Vagas.stream()
                .filter(vaga -> vaga.getTecnologia().equalsIgnoreCase(tecnologia))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public boolean deletarVagas(int idVagas) {
        return Vagas.removeIf(Vaga -> Vaga.getId() == idVagas);
    }

    public boolean atualizarVagas(int idVagas, Vaga atualizado) {
        for (int i = 0; i < Vagas.size(); i++) {
            if (Vagas.get(i).getId() == idVagas) {
                Vagas.set(i, atualizado);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Vaga> listarVagas() {
        return new ArrayList<>(Vagas);
    }

    public boolean aprovarVaga(int idVaga) {
        for (Vaga vagas : Vagas) {
            if (vagas.getId() == idVaga) {
                vagas.setAprovada(true);
                return true;
            }
        }
        return false;
    }
}
