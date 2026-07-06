package com.vagasTI.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Vaga {
    private int id;
    private String area;
    private String tecnologia ;
    private String desc;
    private String cnpj;
    private String cepVaga;
    private int quantVagas;
    private boolean aprovada;
    private int idRecrutador;
}
