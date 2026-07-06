package com.vagasTI.Request;

import com.vagasTI.Model.Candidato;
import lombok.Getter;

    @Getter
    public class AtualizarCandidatoRequest {
        private int id;
        private Candidato candidato;
    }
