package br.com.estudos.java_mongodb.cadastrocliente.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Document(collection = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Clientes {
    @Id
    private String id;
    private String nome;
    private int idade;
}
