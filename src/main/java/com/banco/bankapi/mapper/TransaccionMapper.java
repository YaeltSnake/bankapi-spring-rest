package com.banco.bankapi.mapper;

import com.banco.bankapi.domain.CuentaBancaria;
import com.banco.bankapi.dto.TransaccionAPIExternaDTO;
import com.banco.bankapi.dto.TransaccionDTO;
import com.banco.bankapi.dto.TransaccionDetalleDTO;
import com.banco.bankapi.dto.TransaccionReporteDTO;
import com.banco.bankapi.model.Transaccion;
import org.springframework.stereotype.Component;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class TransaccionMapper {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public TransaccionDTO toDTO(Transaccion t){
        return new TransaccionDTO(
                t.getMonto(),
                t.getTipo().name()
        );
    }

    public TransaccionReporteDTO toReporteDTO(Transaccion t){
        return new TransaccionReporteDTO(
                t.getMonto(),
                t.getTipo().name(),
                formatearFecha(t.getFecha())
        );
    }

    public TransaccionDetalleDTO toDetalleDTO(Transaccion t){
        return new TransaccionDetalleDTO(
                t.getMonto(),
                t.getTipo().name(),
                getIdOrigen(t.getOrigen()),
                getIdDestino(t.getDestino())
        );
    }

    public TransaccionAPIExternaDTO toAPI(Transaccion t){
        return new TransaccionAPIExternaDTO(
                t.getMonto(),
                t.getTipo().name()
        );
    }

    // Metodo para obtener fecha
    public String formatearFecha(LocalDateTime fecha){
        return fecha != null ? fecha.format(FORMATTER):"";
    }

    // Metodos para obtener origen/destino
    public Integer getIdOrigen(CuentaBancaria cuentaOrigen){
        return cuentaOrigen != null ? cuentaOrigen.getID_CUENTA(): null;
    }

    public Integer getIdDestino(CuentaBancaria cuentaDestino){
        return cuentaDestino != null ? cuentaDestino.getID_CUENTA() : null;
    }

}
