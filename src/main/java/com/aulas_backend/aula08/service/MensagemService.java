package com.aulas_backend.aula08.service;

import com.aulas_backend.aula08.model.Mensagem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MensagemService {
    private List<Mensagem> mensagens = new ArrayList<>();

    public List<Mensagem> listar() {
        return mensagens;
    }

    public Mensagem adicionar(Mensagem mensagem) {
        mensagens.add(mensagem);
        return mensagem;
    }

    public Mensagem buscarPorId(int index) {
        if (index < 0 || index >= mensagens.size()) {
            return null;
        }

        return mensagens.get(index);
    }

    public Mensagem atualizar(int index, Mensagem mensagem) {
        if (index < 0 || index >= mensagens.size()) {
            return null;
        }

        mensagens.set(index, mensagem);
        return mensagem;
    }

    public Mensagem remover(int index) {
        if (index < 0 || index >= mensagens.size()) {
            return null;
        }

        return mensagens.remove(index);
    }
}
