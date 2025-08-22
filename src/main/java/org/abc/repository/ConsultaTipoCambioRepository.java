package org.abc.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.abc.model.ConsultaTipoCambio;

import java.time.LocalDateTime;

@ApplicationScoped
public class ConsultaTipoCambioRepository implements PanacheRepository<ConsultaTipoCambio> {

    public long contarConsultasHoy(String dni, LocalDateTime inicio, LocalDateTime fin) {
        return find("dni = ?1 and fechaConsulta between ?2 and ?3", dni, inicio, fin)
                .count();
    }
}
