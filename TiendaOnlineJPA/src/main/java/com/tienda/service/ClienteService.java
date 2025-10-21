package com.tienda.service;

import com.tienda.dto.CreateClienteDto;
import com.tienda.entity.Cliente;
import com.tienda.entity.Direccion;
import com.tienda.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {
    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo){this.repo=repo;}

    @Transactional
    public Cliente crearCliente(CreateClienteDto dto){
        Cliente c = new Cliente();
        c.setNombre(dto.nombre());
        c.setEmail(dto.email());
        if (dto.direccion() != null){
            Direccion d = new Direccion();
            d.setCalle(dto.direccion().calle());
            d.setCiudad(dto.direccion().ciudad());
            d.setPais(dto.direccion().pais());
            d.setZip(dto.direccion().zip());
            c.setDireccion(d);
        }
        return repo.save(c);
    }
}
