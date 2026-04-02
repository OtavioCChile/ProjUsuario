package com.example.usuario.controllers;

import com.example.usuario.model.Endereco;
import com.example.usuario.service.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/endereco")
public class EnderecoController {

    @Autowired
    private EnderecoService enderecoService;

    @PostMapping
    public Endereco save(@RequestBody Endereco endereco){
        return enderecoService.save(endereco);
    }
    @GetMapping
    public List<Endereco> findAll(){
        return  enderecoService.findAll();
    }
}
