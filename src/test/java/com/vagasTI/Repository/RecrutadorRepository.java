package com.vagasTI.Repository;

import com.vagasTI.Model.Recrutador;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;


@Repository
public class RecrutadorRepository {
    final private static ArrayList<Recrutador> Recrutadores = new ArrayList<>();

    public void salvarRecrutador (Recrutador recrutador){
        Recrutadores.add(recrutador);
    }

    public Recrutador buscarRecrutador (int idRecrutador){
        return Recrutadores.stream ().filter(recrutador -> (
                recrutador.getId () == idRecrutador)) .findFirst()
                .orElse(null);
    }

    public boolean deletarRecrutador (int idRecrutador){
         return  Recrutadores.removeIf (Recrutador -> Recrutador.getId () == idRecrutador);
    }

    public boolean atualizarRecrutador (int idRecrutador, Recrutador atualizado){
        for (int i = 0;i<Recrutadores.size ();i++){
            if (idRecrutador == Recrutadores.get(i).getId ()){
                Recrutadores.set(i,atualizado);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Recrutador> listarRecrutador() {
        return new ArrayList<>(Recrutadores);
    }

}
