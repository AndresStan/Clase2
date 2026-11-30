package org.iesch.EjercicioDeConsultas.servicio;

import org.iesch.EjercicioDeConsultas.DTOs.ClienteDto;
import org.iesch.EjercicioDeConsultas.modelo.Cliente;
import org.iesch.EjercicioDeConsultas.modelo.Coche;
import org.iesch.EjercicioDeConsultas.repositorio.ClienteRepositorio;
import org.iesch.EjercicioDeConsultas.repositorio.CocheRepositorio;
import org.iesch.EjercicioDeConsultas.repositorio.RevisionRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class servicio {

    @Autowired
    ClienteRepositorio clienteRepositorio;

    @Autowired
    CocheRepositorio cocheRepositorio;

    @Autowired
    RevisionRepositorio revisionRepositorio;


    public List<Cliente> clientesPorColor(String color) {
        List<Coche> listaCoches = cocheRepositorio.findDistinctByColor(color);
        List<Cliente> listaClientes = new ArrayList<>();
        for (Coche o : listaCoches){
            listaClientes.add(o.getCliente());
        }
        return listaClientes;
    }

    public List<Cliente> clientesPorPrecioMayorQue(BigDecimal precio) {

        List<Coche> listaCoches = cocheRepositorio.findDistinctByPrecioGreaterThan(precio);
        List<Cliente> clienteList = new ArrayList<>();
        for (Coche c : listaCoches){
            clienteList.add(c.getCliente());
        }
        return clienteList;
    }

    public List<ClienteDto> clientesConMasCoches() {
        return cocheRepositorio.obtenerClienteConMasCoches();
    }
}
