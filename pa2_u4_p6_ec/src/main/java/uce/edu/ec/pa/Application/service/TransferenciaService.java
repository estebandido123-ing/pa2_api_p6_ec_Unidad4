package uce.edu.ec.pa.Application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.Application.Interception.MedirTiempoInterceptor;
import jakarta.inject.Inject;
import uce.edu.ec.pa.Application.Interception.MedirTiempo;

@ApplicationScoped
@Transactional
public class TransferenciaService {
    
    @Inject
    private CuentaBancariaService cuentaBancariaService;
    @Inject
    private MailService mailService;
    @Inject
    private AuditoriaService auditoriaService;

    @MedirTiempo    
    public String realizarTransferencia(String CuentaOrigen, String CuentaDestino, BigDecimal monto) {
        
        this.cuentaBancariaService.agregaMonto(CuentaDestino, monto);
        this.cuentaBancariaService.restaMonto(CuentaOrigen, monto);
        
        this.mailService.enviarMail("Esteban", "Transferencia realizada", "Se ha realizado una transferencia desde " + CuentaOrigen + " hacia " + CuentaDestino + " por un monto de " + monto);

        this.auditoriaService.guardar("Transferencia realizada desde " + CuentaOrigen + " hacia " + CuentaDestino + " por un monto de " + monto);

        
        String mensaje = "Transferencia realizada desde " + CuentaOrigen + " hacia " + CuentaDestino + " por un monto de " + monto;
        
        return mensaje;
    }

    @MedirTiempo    
    public String realizarTransferenciaReactiva(String CuentaOrigen, String CuentaDestino, BigDecimal monto) {
        
        Uni<BigDecimal> montoDestino = this.cuentaBancariaService.agregarMontoPromesa(CuentaDestino, monto);
        Uni<BigDecimal> montoOrigen = this.cuentaBancariaService.restarMontoPromesa(CuentaOrigen, monto);

        this.mailService.enviarMail("Esteban", "Transferencia realizada", "Se ha realizado una transferencia desde " + CuentaOrigen + " hacia " + CuentaDestino + " por un monto de " + monto);

        this.auditoriaService.guardar("Transferencia realizada desde " + CuentaOrigen + " hacia " + CuentaDestino + " por un monto de " + monto);

        BigDecimal Origen;
        BigDecimal Destino;
        Uni.combine().all().unis(montoDestino, montoOrigen).asTuple().subscribe().with(result -> {
            System.out.println("Monto destino: " + result.getItem1());
            System.out.println("Monto origen: " + result.getItem2());
        });

        String mensaje = "Transferencia realizada desde " + CuentaOrigen + " hacia " + CuentaDestino + " por un monto de " + monto;
        
        return mensaje;
    }


}
