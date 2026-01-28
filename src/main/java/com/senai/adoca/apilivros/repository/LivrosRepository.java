package com.senai.adoca.apilivros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.adoca.apilivros.repository.Livro;

@Repository
public interface LivrosRepository extends JpaRepository<Livro, Long> {
}
