package com.vagasTI.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity

public class Pessoa {
    @Id
    private int id;
    private String nome;
    private int idade;
    private String email;
    private String cpf;
    private String telefone;
    private String cep;
}
