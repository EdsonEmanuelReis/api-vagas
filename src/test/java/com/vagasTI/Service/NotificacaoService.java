package com.vagasTI.Service;

import com.vagasTI.Model.Notificacao;
import com.vagasTI.Repository.NotificacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor

public class NotificacaoService {
    private final NotificacaoRepository notificacaoRepository;

    public boolean salvarNotificacao (Notificacao notificacao){
        if (notificacao.getId()<=0) return false;
        if (notificacao.getDestinatario ()<=0) return false;
        if (notificacao.getMensagem().isBlank()) return false;
        if (notificacao.getDataEnvio().isBlank ()) return false;

        notificacaoRepository.save(notificacao);
        return true;
    }

    public boolean deletarNotificacao(int idNotificacao) {
        if (idNotificacao <= 0) return false;
        if (!notificacaoRepository.existsById(idNotificacao)) return false;
        notificacaoRepository.deleteById(idNotificacao);
        return true;
    }

    public Notificacao buscarNotificacao (int idNotificacao){
        return notificacaoRepository.findById(idNotificacao).orElse(null);
    }

    public List <Notificacao> listarNotificacao (){
        return notificacaoRepository.findAll();
    }

}
