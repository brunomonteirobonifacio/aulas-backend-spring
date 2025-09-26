package com.aulas_backend.aula08.controller;

import com.aulas_backend.aula08.dto.ErrorResponseDto;
import com.aulas_backend.aula08.dto.ResponseDto;
import com.aulas_backend.aula08.model.Mensagem;
import com.aulas_backend.aula08.service.MensagemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {

    @Autowired
    private MensagemService mensagemService;

    @GetMapping
    public ResponseEntity<ResponseDto<List<Mensagem>>> listar() {
        List<Mensagem> allMensagens = mensagemService.listar();
        if (allMensagens.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(new ResponseDto<>(allMensagens));
    }

    @GetMapping("/{index}")
    public ResponseEntity<ResponseDto<Mensagem>> buscarPorId(@PathVariable int index) {
        Mensagem mensagem = mensagemService.buscarPorId(index);
        if (mensagem == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new ResponseDto<>(mensagem));
    }

    @PostMapping
    public ResponseEntity<ResponseDto<Mensagem>> adicionar(@RequestBody Mensagem mensagem) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto<>(mensagemService.adicionar(mensagem), "Mensagem criada com sucesso!"));
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<ResponseDto<Mensagem>> remover(@PathVariable int index) {
        Mensagem mensagemRemovida = mensagemService.remover(index);
        if (mensagemRemovida == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new ResponseDto<>(mensagemRemovida, "Mensagem removida com sucesso!"));
    }

    @PutMapping("/{index}")
    public ResponseEntity<ResponseDto<Mensagem>> atualizar(@PathVariable int index, @RequestBody Mensagem mensagem) {
        Mensagem newMensagem = mensagemService.atualizar(index, mensagem);
        if (newMensagem == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new ResponseDto<>(newMensagem, "Mensagem atualizada com sucesso!"));
    }
}
