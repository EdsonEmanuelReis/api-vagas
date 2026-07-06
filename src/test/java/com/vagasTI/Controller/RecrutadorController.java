package com.vagasTI.Controller;

import com.vagasTI.Model.Recrutador;
import com.vagasTI.Request.AtualizarRecrutadorRequest;
import com.vagasTI.Service.RecrutadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/recrutador")

public class RecrutadorController {

    private final RecrutadorService recrutadorService;

    @PostMapping("/cadastrarRecrutador")
    public ResponseEntity<String> cadastrarRecrutador (@RequestBody Recrutador recrutador){
        boolean resultado = recrutadorService.registrarRecrutador (recrutador);
        if (resultado) return ResponseEntity.status(HttpStatus.CREATED).body("Cadastrado recrutador");
        return ResponseEntity.badRequest().body ("Erro ao cadastrar recrutador");
    }

    @DeleteMapping("/deletarRecrutador")
    public ResponseEntity <Void> deletarRecrutador (@RequestParam int id){
        boolean resultado = recrutadorService.deletarRecrutador(id);
        if (resultado) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/buscarRecrutador")
    public ResponseEntity <Recrutador> buscaRecrutador (@RequestParam int id){
        return ResponseEntity.ok(recrutadorService.buscarRecrutadorService(id));
    }

    @GetMapping ("/listarRecrutadores")
    public ResponseEntity<List<Recrutador>> listarRecrutador (){return ResponseEntity.ok(recrutadorService.listarRecrutador());}

    @PutMapping("/atualizarRecrutador")
    public ResponseEntity<String> atualizarCandidatos(@RequestBody AtualizarRecrutadorRequest requestRecrutador) {
        boolean resultado = recrutadorService.atualizarRecrutadorService(
                requestRecrutador.getId(),
                requestRecrutador.getRecrutador()
        );

        if (resultado) return ResponseEntity.ok("Recrutador atualizado com sucesso");
        return ResponseEntity.badRequest().body("Recrutador não encontrado");
    }



}
