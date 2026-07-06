package com.vagasTI.Service;

import com.vagasTI.Model.Notificacao;
import com.vagasTI.Repository.NotificacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor

public class NotificacaoService {
    private final NotificacaoRepository notificacaoRepository;

    public boolean salvarNotificacao (Notificacao notificacao){
        if (notificacao.getId()<=0) return false;
        if (notificacao.getDestinatario ()<=0) return false;
        if (notificacao.getMensagem().isBlank()) return false;
        if (notificacao.getDataEnvio().isBlank ()) return false;

        notificacaoRepository.salvarNotificacao(notificacao);
        return true;
    }

    public boolean deletarNotificacao (int idNotificacao){
       if (idNotificacao <=0) return false;
       return notificacaoRepository.deletarNoti(idNotificacao);
    }

    public Notificacao buscarNotificacao (int idNotificacao){
        return notificacaoRepository.buscarNotificacao(idNotificacao);
    }

    public ArrayList <Notificacao> listarNotificacao (){
        return notificacaoRepository.listarNotificacao();
    }

}
