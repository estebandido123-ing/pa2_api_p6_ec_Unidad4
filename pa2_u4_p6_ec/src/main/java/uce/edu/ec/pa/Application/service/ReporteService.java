package uce.edu.ec.pa.Application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.Domain.model.Reporte;
import uce.edu.ec.pa.Infraestructure.repository.ReporteRepositoryImpl;

@Transactional
@ApplicationScoped
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    public List<Reporte> buscarTodos(){
        //return (List<Reporte>) this.reporteRepositoryImpl.findByIds(null);
                return this.reporteRepositoryImpl.listAll();
    }

    

    
    public Reporte buscarPorId(Integer id){
        return this.reporteRepositoryImpl.findById(id);
    }

    
    public void guardar(Reporte reporte){
        this.reporteRepositoryImpl.persist(reporte);
    }

    
    public void actualizar(Reporte reporteActualizado, Integer id){
        //this.reporteRepositoryImpl.getEntityManager().merge(reporte);
        Reporte reporteBase = this.buscarPorId(id);
        reporteBase.setNumero(reporteActualizado.getNumero());
        reporteBase.setTitulo(reporteActualizado.getTipo());


    
    }

    public void actualizar2(Reporte reporte){
        this.reporteRepositoryImpl.getEntityManager().merge(reporte);
        Reporte reporteBase = this.buscarPorId(reporte.getId());
    
    }

    public void eliminar(Integer id){
        this.reporteRepositoryImpl.deleteById(id);
        
    }
    
}