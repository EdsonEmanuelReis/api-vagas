package com.vagasTI.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class Vaga {
    @Id
    private int id;
    private String area;
    private String tecnologia ;
    private String descricao;
    private String cnpj;
    private String cepVaga;
    private int quantVagas;
    private boolean aprovada;
    private int idRecrutador;
}
