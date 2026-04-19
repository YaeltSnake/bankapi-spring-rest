package com.banco.bankapi.repository;

import com.banco.bankapi.domain.CuentaBancaria;
import com.banco.bankapi.domain.Usuario;

import java.util.List;
import java.util.Optional;

public interface CuentaRepository {

    void save(CuentaBancaria cuenta);

    Optional<CuentaBancaria> findCuentaByUser(Usuario usuario);

    Optional<CuentaBancaria> findCuentaById(int id);

    void delete(int id);

    List<CuentaBancaria> findAll();


}
