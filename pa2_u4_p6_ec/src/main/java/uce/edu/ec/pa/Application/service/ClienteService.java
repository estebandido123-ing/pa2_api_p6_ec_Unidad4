package uce.edu.ec.pa.Application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.Domain.model.Cliente;
import uce.edu.ec.pa.Infraestructure.repository.ClienteRepositoryImpl;

@Transactional
@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteRepositoryImpl clienteRepositoryImpl;

    // 1. BUSCAR TODOS
    public List<Cliente> buscarTodos(){
        return this.clienteRepositoryImpl.listAll();
    }

    // 2. BUSCAR POR ID
    public Cliente buscarPorId(Integer id){
        return this.clienteRepositoryImpl.findById(id);
    }

    // 3. GUARDAR (CREATE)
    public void guardar(Cliente cliente){
        this.clienteRepositoryImpl.persist(cliente);
    }

    // 4. ACTUALIZAR (Versión manual)
    public void actualizar(Cliente clienteActualizado, Integer id){
        Cliente clienteBase = this.buscarPorId(id);
        clienteBase.setCedula(clienteActualizado.getCedula());
        clienteBase.setNombre(clienteActualizado.getNombre());
        clienteBase.setApellido(clienteActualizado.getApellido());
    }

    // 5. ACTUALIZAR 2 (Versión con Merge)
    public void actualizar2(Cliente cliente){
        this.clienteRepositoryImpl.getEntityManager().merge(cliente);
        Cliente clienteBase = this.buscarPorId(cliente.getId());
    }

    // 6. ELIMINAR (DELETE)
    public void eliminar(Integer id){
        this.clienteRepositoryImpl.deleteById(id);
    }  
}