package br.com.estudos.java_mongodb.cadastrocliente.service;

import br.com.estudos.java_mongodb.cadastrocliente.domain.Clientes;
import br.com.estudos.java_mongodb.cadastrocliente.repository.ClientesRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientesService {
    @Value("${spring.data.mongodb.uri}")
    private String mongoUri;

    private final ClientesRepository repository;
    public ClientesService(ClientesRepository repository){
        this.repository = repository;
    }

    public Clientes salvar(Clientes clientes){
        return repository.save(clientes);
    }
    public void deletar(String id){
        repository.deleteById(id);
    }
    public Clientes buscarPorId(String id){
        return repository.findById(id).orElseThrow( () -> new RuntimeException("Id Cliente não encontrado"));
    }
    public List<Clientes> listarTodos() {
        System.out.println(repository.toString());
        System.out.println(mongoUri);
        return repository.findAll();
    }
    public Clientes atualizar(String id, Clientes clienteAtualizado) {
        Clientes existente = buscarPorId(id);
        existente.setNome(clienteAtualizado.getNome());
        existente.setIdade(clienteAtualizado.getIdade());
        return repository.save(existente);
    }
}
