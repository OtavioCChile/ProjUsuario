package com.example.usuario.controllers;

import com.example.usuario.model.Endereco;
import com.example.usuario.model.Usuario;
import com.example.usuario.service.EnderecoService;
import com.example.usuario.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private EnderecoService enderecoService;

    @PostMapping
    public Usuario save(@RequestBody Usuario usuario) {

        Endereco endereco = enderecoService.save(usuario.getEndereco());
        usuario.setEndereco(endereco);
        return usuarioService.save(usuario);
    }

    @GetMapping
    public List<Usuario> findAll(){
        return usuarioService.findAll();
    }

}
