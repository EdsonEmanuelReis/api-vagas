package com.vagasTI.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Pessoa {
    private int id;
    private String nome;
    private int idade;
    private String email;
    private String cpf;
    private String telefone;
    private String cep;
}
