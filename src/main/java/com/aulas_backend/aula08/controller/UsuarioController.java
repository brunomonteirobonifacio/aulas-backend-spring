package com.aulas_backend.aula08.controller;

import com.aulas_backend.aula08.dto.ResponseDto;
import com.aulas_backend.aula08.model.Usuario;
import com.aulas_backend.aula08.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<ResponseDto<List<Usuario>>> listar() {
        List<Usuario> allMensagens = usuarioService.listar();
        if (allMensagens.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(new ResponseDto<>(allMensagens));
    }

    @GetMapping("/{index}")
    public ResponseEntity<ResponseDto<Usuario>> buscarPorId(@PathVariable int index) {
        Usuario mensagem = usuarioService.buscarPorId(index);
        if (mensagem == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new ResponseDto<>(mensagem));
    }

    @PostMapping
    public ResponseEntity<ResponseDto<Usuario>> adicionar(@RequestBody Usuario usuario) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto<>(usuarioService.adicionar(usuario), "Usuário criado com sucesso!"));
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<ResponseDto<Usuario>> remover(@PathVariable int index) {
        Usuario mensagemRemovida = usuarioService.remover(index);
        if (mensagemRemovida == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new ResponseDto<>(mensagemRemovida, "Usuário removido com sucesso!"));
    }

    @PutMapping("/{index}")
    public ResponseEntity<ResponseDto<Usuario>> atualizar(@PathVariable int index, @RequestBody Usuario mensagem) {
        Usuario newUsuario = usuarioService.atualizar(index, mensagem);
        if (newUsuario == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new ResponseDto<>(newUsuario, "Usuário atualizado com sucesso!"));
    }
}
