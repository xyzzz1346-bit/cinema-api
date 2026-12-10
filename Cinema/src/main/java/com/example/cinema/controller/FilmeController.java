package com.example.cinema.controller;

import com.example.cinema.entities.Filme;
import com.example.cinema.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    @Autowired
    private FilmeRepository filmeRepository;

    @GetMapping
    public List<Filme> listarTodos() {
        return filmeRepository.findAll();
    }

    @PostMapping
    public Filme cadastrar(@RequestBody Filme filme) {
        return (Filme) filmeRepository.save(filme);
    }
}