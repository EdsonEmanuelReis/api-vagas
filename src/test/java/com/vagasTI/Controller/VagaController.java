package com.vagasTI.Controller;

import com.vagasTI.Model.Vaga;
import com.vagasTI.Request.AtualizarVagaRequest;
import com.vagasTI.Service.VagasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/vaga")

public class VagaController {

    private final VagasService vagasService;

    @PostMapping("/salvarVaga")
    public ResponseEntity<String> salvarVaga (@RequestBody Vaga vaga){
        boolean resultado = vagasService.salvarVagas (vaga);
        if (resultado) return ResponseEntity.status(HttpStatus.CREATED).body("Vaga salva");
        return ResponseEntity.badRequest().body ("Erro ao salvar vaga");
    }

    @DeleteMapping("/deletarVaga")
    public ResponseEntity <Void> deletarVaga (@RequestParam int id){
        boolean resultado = vagasService.deletarVagas(id);
        if (resultado) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/buscarVaga")
    public ResponseEntity <Vaga> buscaRecrutador (@RequestParam int id){
        return ResponseEntity.ok(vagasService.buscarVagas(id));
    }

    @GetMapping ("/listarVaga")
    public ResponseEntity<List<Vaga>> listarVaga (){return ResponseEntity.ok(vagasService.listarVaga());}

    @PutMapping("/atualizarVaga")
    public ResponseEntity<String> atualizarVaga(@RequestBody AtualizarVagaRequest requestVaga) {
        boolean resultado = vagasService.atualizarVagas(
                requestVaga.getIdVaga(),
                requestVaga.getVaga()
        );

        if (resultado) return ResponseEntity.ok("Vaga atualizada com sucesso");
        return ResponseEntity.badRequest().body("Vaga não encontrada");
    }

    @PatchMapping("/aprovarVaga")
    public ResponseEntity<String> aprovarVaga(@RequestParam int id) {
        boolean resultado = vagasService.aprovarVaga(id);
        if (resultado) return ResponseEntity.ok("Vaga aprovada");
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/buscarPorArea")
    public ResponseEntity<List<Vaga>> buscarPorArea(@RequestParam String area) {
        return ResponseEntity.ok(vagasService.buscarPorArea(area));
    }

    @GetMapping("/buscarPorTecnologia")
    public ResponseEntity<List<Vaga>> buscarPorTecnologia(@RequestParam String tecnologia) {
        return ResponseEntity.ok(vagasService.buscarPorArea(tecnologia));
    }

}
