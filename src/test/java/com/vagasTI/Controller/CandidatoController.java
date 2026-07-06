package com.vagasTI.Controller;

import com.vagasTI.Model.Candidato;
import com.vagasTI.Request.AtualizarCandidatoRequest;
import com.vagasTI.Service.CandidatoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/candidato")

public class CandidatoController {
    private final CandidatoService candidatoService;

    @PostMapping ("/cadastrarCandidato")
    public ResponseEntity<String> cadastrarCandidato (@RequestBody Candidato candidato){
        boolean resultado = candidatoService.registrarCandidato (candidato);
        if (resultado) return ResponseEntity.status(HttpStatus.CREATED).body("Cadastrado candidato");
        return ResponseEntity.badRequest().body ("Erro ao cadastrar candidato");
    }

    @DeleteMapping("/deletarCandidato")
    public ResponseEntity <Void> deletarCandidato (@RequestParam int id){
        boolean resultado = candidatoService.deletarCandidato(id);
        if (resultado) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/buscarCandidato")
    public ResponseEntity <Candidato> buscarCandidato (@RequestParam int id){
        Candidato candidato = candidatoService.buscarCandidatoService(id);
        if (candidato == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(candidato);
    }

    @GetMapping ("/listarCandidatos")
    public ResponseEntity<List<Candidato>> listarCandidatos (){return ResponseEntity.ok(candidatoService.listarCandidato());}

    @PutMapping("/atualizarCandidato")
    public ResponseEntity<String> atualizarCandidatos(@RequestBody AtualizarCandidatoRequest requestCandidato) {
        boolean resultado = candidatoService.atualizarCandidatoService(
                requestCandidato.getId(),
                requestCandidato.getCandidato()
        );

        if (resultado) return ResponseEntity.ok("Candidato atualizado com sucesso");
        return ResponseEntity.badRequest().body("Candidato não encontrado");
    }



}

