package com.barella.esoft.controllers;

import com.barella.esoft.models.ClienteModel;
import com.barella.esoft.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/clientes")
public class ClienteController {
    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ClienteModel criarCliente(@RequestBody ClienteModel cliente) {
        return clienteService.criar(cliente);
    }

    @GetMapping
    public List<ClienteModel> listarClientes(){
        return clienteService.listarClientes();
    }

}
