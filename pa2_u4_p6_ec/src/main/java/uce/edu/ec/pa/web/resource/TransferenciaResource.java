package uce.edu.ec.pa.web.resource;

import java.math.BigDecimal;

public class TransferenciaResource {

    private String CuentaOrigen;
    private String CuentaDestino;
    private BigDecimal monto;

    public String getCuentaOrigen() {
        return CuentaOrigen;
    }

    public void setCuentaOrigen(String cuentaOrigen) {
        CuentaOrigen = cuentaOrigen;
    }

    public String getCuentaDestino() {
        return CuentaDestino;
    }

    public void setCuentaDestino(String cuentaDestino) {
        CuentaDestino = cuentaDestino;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    /*Uni.combine().all().unis(montoDestino, montoOrigen).asTuple().map(result -> {
            String mensaje = "Transferencia realizada desde " + CuentaOrigen + " hacia " + CuentaDestino + " por un monto de " + monto;
            System.out.println("Monto destino: " + result.getItem1());
            System.out.println("Monto origen: " + result.getItem2());
            return mensaje;
        }).toString();*/

}
