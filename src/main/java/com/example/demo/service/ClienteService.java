package com.example.demo.service;

import com.example.demo.models.Cliente;
import com.example.demo.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente cadastrarCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarClientes(String nome) {
        if (nome != null) {
            return clienteRepository.findByNome(nome);
        }

        return clienteRepository.findAll();
    }

    public Cliente get(UUID id) {
        return clienteRepository.findById(id).get();
    }

    public Cliente atualizar(UUID id, Cliente newProduto) {
        Cliente produtoExistente = clienteRepository.findById(id).get();
        produtoExistente.setNome(newProduto.getNome());
        produtoExistente.setEmail(newProduto.getEmail());

        return clienteRepository.save(produtoExistente);
    }

    public Cliente remover(UUID id) {
        Cliente produtoExistente = clienteRepository.findById(id).get();
        clienteRepository.delete(produtoExistente);

        return produtoExistente;
    }
}
