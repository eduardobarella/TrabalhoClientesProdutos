package com.barella.esoft.services;

import com.barella.esoft.models.ClienteModel;
import com.barella.esoft.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    public ClienteModel criar(ClienteModel clienteModel) {
        return clienteRepository.save(clienteModel);
    }

    public List<ClienteModel> listarClientes() {
        return clienteRepository.findAll();
    }
}
