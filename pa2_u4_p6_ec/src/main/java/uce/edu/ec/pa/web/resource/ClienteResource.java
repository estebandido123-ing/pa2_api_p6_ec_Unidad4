package uce.edu.ec.pa.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.pa.Application.service.ClienteService;
import uce.edu.ec.pa.Domain.model.Cliente;

@Path("/clientes")
public class ClienteResource {

    @Inject
    private ClienteService clienteService;

    // GET: http://localhost:8080/clientes/porId/1
    @Path("/porId/{id1}")
    @GET
    public Cliente buscarPorId(@PathParam("id1") Integer id){
        return this.clienteService.buscarPorId(id);
    }

    // GET: http://localhost:8080/clientes/todos
    @Path("/todos")
    @GET
    public List<Cliente> buscarTodos(){
        return this.clienteService.buscarTodos();
    }

    // POST: http://localhost:8080/clientes/guardar
    @Path("/guardar")
    @POST
    public void guardar(Cliente cliente){
        this.clienteService.guardar(cliente);
    }

    // PUT: http://localhost:8080/clientes/actualizar/1
    @Path("/actualizar/{id1}")
    @PUT
    public void actualizar(Cliente cliente, @PathParam("id1") Integer id){
        this.clienteService.actualizar(cliente, id);
    }

    // DELETE: http://localhost:8080/clientes/eliminar/1
    @Path("/eliminar/{id1}")
    @DELETE
    public void eliminar(@PathParam("id1") Integer id){
        this.clienteService.eliminar(id);
    }
}