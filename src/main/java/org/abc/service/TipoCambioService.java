package org.abc.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.abc.client.TipoCambioApiClient;
import org.abc.client.TipoCambioResponse;
import org.abc.model.ConsultaTipoCambio;
import org.abc.repository.ConsultaTipoCambioRepository;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.LocalDate;
import java.time.LocalDateTime;

@ApplicationScoped
public class TipoCambioService {

    private static final int LIMITE_CONSULTAS = 10;

    @Inject
    ConsultaTipoCambioRepository consultaTipoCambioRepository;

    @Inject
    @RestClient
    TipoCambioApiClient tipoCambioApiClient;

    @Transactional
    public TipoCambioResponse consultarTipoCambio(String dni) {
        LocalDate hoy = LocalDate.now();
        LocalDateTime inicio = hoy.atStartOfDay();
        LocalDateTime fin = hoy.plusDays(1).atStartOfDay();

        long consultasHoy = consultaTipoCambioRepository.contarConsultasHoy(dni, inicio, fin);

        if (consultasHoy >= LIMITE_CONSULTAS) {
            throw new RuntimeException("Límite de consultas diarias alcanzado");
        }

        TipoCambioResponse response = tipoCambioApiClient.obtenerTipoCambio();

        ConsultaTipoCambio consulta = new ConsultaTipoCambio();
        consulta.dni = dni;
        consulta.fechaConsulta = LocalDateTime.now();
        consultaTipoCambioRepository.persist(consulta);

        return response;
    }
}
