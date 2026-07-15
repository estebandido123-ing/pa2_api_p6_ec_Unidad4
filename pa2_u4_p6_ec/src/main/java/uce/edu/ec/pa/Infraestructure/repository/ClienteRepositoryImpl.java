package uce.edu.ec.pa.Infraestructure.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.Domain.model.Cliente;

@Transactional
@ApplicationScoped
public class ClienteRepositoryImpl implements PanacheRepositoryBase<Cliente, Integer> {
}