package com.vagasTI.Request;

import com.vagasTI.Model.Vaga;
import lombok.Getter;

@Getter
public class AtualizarVagaRequest {
    private int idVaga;
    private Vaga vaga;
}
