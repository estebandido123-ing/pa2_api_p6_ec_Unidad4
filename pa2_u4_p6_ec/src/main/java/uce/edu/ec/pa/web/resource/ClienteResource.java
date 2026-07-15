package uce.edu.ec.pa.web.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import uce.edu.ec.pa.Application.service.ClienteService;
import uce.edu.ec.pa.Domain.model.Cliente;

@Path("/clientes")
public class ClienteResource {

    @Inject
    private ClienteService clienteService;
    
    public Cliente buscarPorId(Integer id){
        return this.clienteService.buscarPorId(id);
    }

}