package com.example.demo.controller;

import com.example.demo.models.Produto;
import com.example.demo.service.ProdutoService;
import jakarta.annotation.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public ResponseEntity<List<Produto>> listar(@RequestParam @Nullable String nome) {
        return ResponseEntity.ok(produtoService.listarProdutos(nome));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> get(@PathVariable UUID id) {
        return ResponseEntity.ok(produtoService.get(id));
    }

    @GetMapping("/produto-desconhecido")
    public ResponseEntity<List<Produto>> buscarPrecoDesconhecido() {
        return ResponseEntity.ok(produtoService.listarPrecoDesconhecido());
    }

    @PostMapping
    public ResponseEntity<Produto> cadastrar(@RequestBody Produto produto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoService.cadastrarProduto(produto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable UUID id, @RequestBody Produto produto) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(produtoService.atualizar(id, produto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Produto> remover(@PathVariable UUID id) {
        return ResponseEntity.ok(produtoService.remover(id));
    }
}
