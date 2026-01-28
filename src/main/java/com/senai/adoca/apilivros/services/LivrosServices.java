package com.senai.adoca.apilivros.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.adoca.apilivros.models.Livro;
import com.senai.adoca.apilivros.repositories.LivroRepository;

@Service
public class LivrosService {

    @Autowired
    private LivroRepository repository;

    public List<Livro> listarTodos() {
        return repository.findAll();
    }

    public void salvar(Livros livro) {
        // Aqui você pode adicionar validações de negócio
        repository.save(livro);
    }

    public Livros buscarPorId(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Livro não encontrado com ID: " + id));
    }

    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Não é possível excluir: ID inexistente.");
        }
        repository.deleteById(id);
    }
}
