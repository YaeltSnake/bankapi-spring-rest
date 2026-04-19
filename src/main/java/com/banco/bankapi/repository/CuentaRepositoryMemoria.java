package com.banco.bankapi.repository;

import com.banco.bankapi.domain.CuentaBancaria;
import com.banco.bankapi.domain.Usuario;
import com.banco.bankapi.exception.CuentaNoEncontradaException;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CuentaRepositoryMemoria implements CuentaRepository{
    // Escribelo-visualizalo-crealo
    private final List<CuentaBancaria> cuentas;

    public CuentaRepositoryMemoria(){
        this.cuentas = new ArrayList<>();
    }

    @Override
    public void save(CuentaBancaria cuenta) {
        this.cuentas.add(cuenta);
    }

    @Override
    public Optional<CuentaBancaria> findCuentaByUser(Usuario usuario) {
        for (CuentaBancaria c : cuentas){
            if (c.getUsuario().equals(usuario)){
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<CuentaBancaria> findCuentaById(int id) {
        for (CuentaBancaria c : cuentas){
            if (c.getID_CUENTA() == id){
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }

    @Override
    public void delete(int id) {
        CuentaBancaria c = findCuentaById(id)
                .orElseThrow(() -> new CuentaNoEncontradaException("Cuenta no encontrada"));
        cuentas.remove(c);
    }

    @Override
    public List<CuentaBancaria> findAll() {
        return new ArrayList<>(cuentas);
    }

}
