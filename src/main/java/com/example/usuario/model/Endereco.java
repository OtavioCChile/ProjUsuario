package com.example.usuario.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "enderecos")
public class Endereco {

    @Id
    private String id;
    private String logradouro;
    private String cidade;
    private String numero;
    private String cep;
    private String bairro;
}
