package uce.edu.ec.pa.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.pa.Application.service.ReporteService;
import uce.edu.ec.pa.Domain.model.Reporte;


@Path("/reportes")
public class ReporteResource {

    @Inject
    private ReporteService reporteService;

    // http://localhost:8080/reportes/porId/1
    @Path("/porId/{id1}")
    @GET
    public Reporte buscarPorId(@PathParam("id1") Integer id){
        return this.reporteService.buscarPorId(id);
    }

    @Path("/todos")
    @GET
    public List<Reporte> buscarTodos(){
        return this.reporteService.buscarTodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Reporte reporte){
        this.reporteService.guardar(reporte);
    }

    @Path("/actualizar/{id1}")
    @PUT
    public void actualizar(Reporte reporte,@PathParam("id1") Integer id){
        this.reporteService.actualizar(reporte, id);
    }

    @Path("/eliminar/{id1}")
    @DELETE
    public void eliminar(@PathParam("id1") Integer id){
        this.reporteService.eliminar(id);
    }

}
