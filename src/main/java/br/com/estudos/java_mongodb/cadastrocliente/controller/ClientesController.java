package br.com.estudos.java_mongodb.cadastrocliente.controller;

import br.com.estudos.java_mongodb.cadastrocliente.domain.Clientes;
import br.com.estudos.java_mongodb.cadastrocliente.service.ClientesService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClientesController {

    private final ClientesService service;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Clientes criar(@RequestBody Clientes clientes) {
        return service.salvar(clientes);
    }

    @GetMapping
    public List<Clientes> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Clientes buscarPorId(@PathVariable String id) {
        return service.buscarPorId(id);
    }
/*
    @PutMapping("/{id}")
    public Cliente atualizar(@PathVariable String id, @RequestBody Cliente cliente) {
        return service.atualizar(id, cliente);
    }*/

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable String id) {
        service.deletar(id);
    }
}
