package com.banco.bankapi.repository;

import com.banco.bankapi.domain.CuentaBancaria;
import com.banco.bankapi.domain.Usuario;
import com.banco.bankapi.exception.CuentaNoEncontradaException;
import com.banco.bankapi.exception.UsuarioNoEncontradoException;
import com.banco.bankapi.model.Transaccion;
import org.springframework.stereotype.Repository;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Repository
public class TransaccionRepositoryMemoria implements  TransaccionRepository{
    private final Set<Transaccion> transaccions;
    private final UsuarioRepository usuarios;
    private final CuentaRepository cuentas;

    public TransaccionRepositoryMemoria(UsuarioRepository usuarios, CuentaRepository cuentas){
        this.transaccions = new HashSet<>();
        this.usuarios = usuarios;
        this.cuentas = cuentas;
    }

    @Override
    public void save(Transaccion t) {
        transaccions.add(t);
    }

    @Override
    public void delete(Transaccion t) {
        try {
            transaccions.remove(t);
        }catch (Exception e){
            System.out.println("e = " + e);
        }
    }

    @Override
    public Optional<Transaccion> findById(int id) {
        for (Transaccion t: transaccions){
            if (t.getId() == id){
                return Optional.of(t);
            }
        }
        return Optional.empty();
    }

    @Override
    public Set<Transaccion> findByCuenta(int idCuenta) {
        Set<Transaccion> resultado = new HashSet<>();
        CuentaBancaria cuenta = cuentas.findCuentaById(idCuenta)
                .orElseThrow(() -> new CuentaNoEncontradaException("Cuenta no encontrada"));
        for (Transaccion t: transaccions){
            if (t.getOrigen().equals(cuenta) ||
                    (t.getDestino() != null && t.getDestino().equals(cuenta))){
                resultado.add(t);
            }
        }
        return resultado;
    }

    @Override
    public Set<Transaccion> findByUser(int idUser) {
        Set<Transaccion> resultado = new HashSet<>();
        Usuario usuario = usuarios.findById(idUser)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado"));
        for (Transaccion t: transaccions){
            if (t.getOrigen().getUsuario().equals(usuario) ||
                    (t.getDestino() != null && t.getDestino().getUsuario().equals(usuario))){
                resultado.add(t);
            }
        }
        return resultado;
    }

    @Override
    public Set<Transaccion> findAll() {
        return new HashSet<>(transaccions);
    }
}
