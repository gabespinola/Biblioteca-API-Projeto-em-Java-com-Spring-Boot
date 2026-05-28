package com.biblioteca.biblioteca.controller;

import com.biblioteca.biblioteca.service.LivroService;
import com.biblioteca.biblioteca.entity.Livro;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/livros")

public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service){
        this.service = service;
    }

    @PostMapping
    public Livro criar(@RequestBody Livro livro){
        return service.salvar(livro);
    }

    @GetMapping
    public List<Livro> listar(){
        return service.listar();
    }


    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }



}
