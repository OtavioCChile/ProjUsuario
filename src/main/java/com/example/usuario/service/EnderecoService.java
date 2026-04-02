package com.example.usuario.service;

import com.example.usuario.model.Endereco;
import com.example.usuario.repository.EnderecoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnderecoService {

    @Autowired
    private EnderecoRepository enderecoRepository;

    public Endereco save(Endereco endereco){
        return  enderecoRepository.save(endereco);
    }

    public List<Endereco> findAll(){
        return  enderecoRepository.findAll();
    }
}
