package com.example.demo.service;

import com.example.demo.models.Produto;
import com.example.demo.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto cadastrarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos(String nome) {
        if (nome != null) {
            return produtoRepository.findByNome(nome);
        }

        return produtoRepository.findAll();
    }

    public Produto get(UUID id) {
        return produtoRepository.findById(id).get();
    }

    public Produto atualizar(UUID id, Produto newProduto) {
        Produto produtoExistente = produtoRepository.findById(id).get();
        produtoExistente.setNome(newProduto.getNome());
        produtoExistente.setPreco(newProduto.getPreco());

        return produtoRepository.save(produtoExistente);
    }

    public Produto remover(UUID id) {
        Produto produtoExistente = produtoRepository.findById(id).get();
        produtoRepository.delete(produtoExistente);

        return produtoExistente;
    }

    public List<Produto> listarPrecoDesconhecido() {
        return produtoRepository.findByUnknownPrice();
    }
}
