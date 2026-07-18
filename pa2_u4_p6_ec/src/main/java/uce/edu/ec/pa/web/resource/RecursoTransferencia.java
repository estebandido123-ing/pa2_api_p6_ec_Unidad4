package uce.edu.ec.pa.web.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import uce.edu.ec.pa.Application.service.TransferenciaService;

@Path("/transferencia")
public class RecursoTransferencia {

    @Inject
    private TransferenciaService transferenciaService;

    @Path("/realizarTransferencia")
    @POST
    public String realizarTransferencia(TransferenciaResource transferenciaResource) {
        
        return this.transferenciaService.realizarTransferencia(transferenciaResource.getCuentaOrigen(), transferenciaResource.getCuentaDestino(), transferenciaResource.getMonto());
    }

    @Path("/realizarTransferenciaReactiva")
    @POST
    public String realizarTransferenciaReactiva(TransferenciaResource transferenciaResource) {
        
        return this.transferenciaService.realizarTransferenciaReactiva(transferenciaResource.getCuentaOrigen(), transferenciaResource.getCuentaDestino(), transferenciaResource.getMonto());
    }
}
