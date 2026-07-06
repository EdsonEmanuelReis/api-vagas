package com.vagasTI.Repository;

import com.vagasTI.Model.Notificacao;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository

public class NotificacaoRepository {
    final private static ArrayList<Notificacao> notificacaos = new ArrayList<>();

    public void salvarNotificacao(Notificacao notificacao) {
        notificacaos.add(notificacao);
    }


    public Notificacao buscarNotificacao(int idNotificao) {
        return notificacaos.stream()
                .filter(notificacao -> notificacao.getId() == idNotificao)
                .findFirst()
                .orElse(null);
    }

    public boolean deletarNoti(int idNotificacao) {
        return notificacaos.removeIf(notificacao -> notificacao.getId() == idNotificacao);
    }

    public ArrayList<Notificacao> listarNotificacao() {
        return new ArrayList<>(notificacaos);
    }

}
