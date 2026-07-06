package com.vagasTI.Controller;

import com.vagasTI.Model.Notificacao;
import com.vagasTI.Service.NotificacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/notificacao")
public class NotificacaoController {

    private final NotificacaoService notificacaoService;

    @PostMapping("/salvarNotificacao")
    public ResponseEntity<String> cadastrarNotificacao (@RequestBody Notificacao notificacao){
        boolean resultado = notificacaoService.salvarNotificacao (notificacao);
        if (resultado) return ResponseEntity.status(HttpStatus.CREATED).body("Notificacao salva");
        return ResponseEntity.badRequest().body ("Erro ao salvar notificacao");
    }

    @DeleteMapping("/deletarNotificacao")
    public ResponseEntity <Void> deletarNotificacao (@RequestParam int id){
        boolean resultado = notificacaoService.deletarNotificacao(id);
        if (resultado) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/buscarNotificacao")
    public ResponseEntity <Notificacao> buscaNotificacao (@RequestParam int id){
        return ResponseEntity.ok(notificacaoService.buscarNotificacao(id));
    }

    @GetMapping ("/listarNotificacao")
    public ResponseEntity<List<Notificacao>> listarRecrutador (){return ResponseEntity.ok(notificacaoService.listarNotificacao());}

}
