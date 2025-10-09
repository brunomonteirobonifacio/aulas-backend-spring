package com.example.demo.controller;

import com.example.demo.models.Cliente;
import com.example.demo.service.ClienteService;
import jakarta.annotation.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<Cliente>> listar(@RequestParam @Nullable String nome) {
        return ResponseEntity.ok(clienteService.listarClientes(nome));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> get(@PathVariable UUID id) {
        return ResponseEntity.ok(clienteService.get(id));
    }

    @PostMapping
    public ResponseEntity<Cliente> cadastrar(@RequestBody Cliente cliente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.cadastrarCliente(cliente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizar(@PathVariable UUID id, @RequestBody Cliente cliente) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(clienteService.atualizar(id, cliente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Cliente> remover(@PathVariable UUID id) {
        return ResponseEntity.ok(clienteService.remover(id));
    }
}
