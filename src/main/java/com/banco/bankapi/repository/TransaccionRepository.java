package com.banco.bankapi.repository;

import com.banco.bankapi.domain.CuentaBancaria;
import com.banco.bankapi.domain.Usuario;
import com.banco.bankapi.model.Transaccion;

import java.util.Optional;
import java.util.Set;

public interface TransaccionRepository {

    void save(Transaccion t);

    void delete(Transaccion t);

    Optional<Transaccion> findById(int id);

    Set<Transaccion> findByCuenta(int Idcuenta);

    Set<Transaccion> findByUser(int Iduser);

    Set<Transaccion> findAll();
}
