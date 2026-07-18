package uce.edu.ec.pa.Application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaBancariaService {


    public BigDecimal agregaMonto(String numeroCuenta, BigDecimal monto) {

        System.out.println("ID" + Thread.currentThread().threadId());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        } // Simula un retraso de 1 segundo
        
        BigDecimal saldo = BigDecimal.valueOf(1000);
        saldo = saldo.add(monto);
        return saldo; // Agrega el monto al saldo existente
    }

    public BigDecimal restaMonto(String numeroCuenta, BigDecimal monto) {
        
        System.out.println("ID" + Thread.currentThread().threadId());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        } // Simula un retraso de 1 segundo
        
        BigDecimal saldo = BigDecimal.valueOf(2000);
        saldo = saldo.subtract(monto);
        return saldo; // Resta el monto del saldo existente
    }

    public Uni<BigDecimal> agregarMontoPromesa(String numeroCuenta, BigDecimal monto) {
        return Uni.createFrom().item(this.agregaMonto(numeroCuenta, monto)); // Agrega el monto al saldo existente
    }


    public Uni<BigDecimal> restarMontoPromesa(String numeroCuenta, BigDecimal monto) {
        return Uni.createFrom().item(()->{
            return this.restaMonto(numeroCuenta, monto);
        }); // Resta el monto del saldo existente
    }
}
