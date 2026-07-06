package com.vagasTI.Request;

import com.vagasTI.Model.Recrutador;
import lombok.Getter;

@Getter
public class AtualizarRecrutadorRequest {
    private int id;
    private Recrutador recrutador;
}
