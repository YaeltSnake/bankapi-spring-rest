package com.banco.bankapi.mapper;

import com.banco.bankapi.domain.CuentaBancaria;
import com.banco.bankapi.dto.CuentaBancariaDTO;
import com.banco.bankapi.dto.CuentaBancariaDetalleDTO;
import org.springframework.stereotype.Component;

@Component
public class CuentaBancariaMapper {

    public CuentaBancariaDTO toDTO(CuentaBancaria cuenta){
        return new CuentaBancariaDTO(cuenta.getUsuario()
                .getNameUser(), cuenta.getID_CUENTA());
    }

    public CuentaBancariaDetalleDTO toDetalleDTO(CuentaBancaria cuenta){
        return new CuentaBancariaDetalleDTO(cuenta.getUsuario()
                .getNameUser(),
                cuenta.getID_CUENTA(),
                cuenta.getSaldo());
    }
}
