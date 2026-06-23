package ec.edu.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    CuentaBancariaRepository cuentaRepository;

    @Inject
    TransferenciaRepository transferenciaRepository;

    

    public void realizarTransferencia(
            Integer idOrigen,
            Integer idDestino,
            BigDecimal monto) {CuentaBancaria origen =cuentaRepository.buscarPorId(idOrigen);

        CuentaBancaria destino =cuentaRepository.buscarPorId(idDestino);

        if (origen.getSaldo().compareTo(monto) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        origen.setSaldo(
                origen.getSaldo().subtract(monto));

        destino.setSaldo(
                destino.getSaldo().add(monto));

        cuentaRepository.actualizar(origen);
        cuentaRepository.actualizar(destino);

        Transferencia transferencia = new Transferencia();
        transferencia.setMonto(monto);
        transferencia.setFecha(LocalDateTime.now());
        transferencia.setCuentaOrigen(origen);
        transferencia.setCuentaDestino(destino);

        transferenciaRepository.insertar(transferencia);
    }
}
