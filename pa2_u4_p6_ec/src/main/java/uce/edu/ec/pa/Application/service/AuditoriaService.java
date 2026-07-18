package uce.edu.ec.pa.Application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaService {

    public void guardar(String auditoria) {
        System.out.println("ID" + Thread.currentThread().threadId());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("se registra auditoría: " + auditoria);
    }

}
