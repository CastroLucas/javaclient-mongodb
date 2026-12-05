package br.com.estudos.java_mongodb.cadastrocliente.repository;

import br.com.estudos.java_mongodb.cadastrocliente.domain.Clientes;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientesRepository extends MongoRepository<Clientes, String > {
}
