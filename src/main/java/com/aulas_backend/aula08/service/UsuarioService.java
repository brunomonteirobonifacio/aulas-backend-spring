package com.aulas_backend.aula08.service;

import com.aulas_backend.aula08.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {
    private List<Usuario> usuarios = new ArrayList<>();

    public List<Usuario> listar() {
        return usuarios;
    }

    public Usuario adicionar(Usuario usuario) {
        usuarios.add(usuario);
        return usuario;
    }

    public Usuario buscarPorId(int index) {
        if (index < 0 || index >= usuarios.size()) {
            return null;
        }

        return usuarios.get(index);
    }

    public Usuario atualizar(int index, Usuario usuario) {
        if (index < 0 || index >= usuarios.size()) {
            return null;
        }

        usuarios.set(index, usuario);
        return usuario;
    }

    public Usuario remover(int index) {
        if (index < 0 || index >= usuarios.size()) {
            return null;
        }

        return usuarios.remove(index);
    }
}
