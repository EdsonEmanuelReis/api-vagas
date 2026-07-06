package com.vagasTI.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Notificacao {
    private int id;
    private String mensagem;
    private int destinatario;
    private String dataEnvio;
    private boolean lida;

}
