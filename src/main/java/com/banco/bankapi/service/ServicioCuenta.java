package com.banco.bankapi.service;
import com.banco.bankapi.domain.CuentaBancaria;
import com.banco.bankapi.domain.Usuario;
import com.banco.bankapi.dto.CuentaBancariaDTO;
import com.banco.bankapi.dto.CuentaBancariaDetalleDTO;
import com.banco.bankapi.dto.UsuarioDTO;
import com.banco.bankapi.exception.CuentaNoEncontradaException;
import com.banco.bankapi.exception.UsuarioNoEncontradoException;
import com.banco.bankapi.mapper.CuentaBancariaMapper;
import com.banco.bankapi.repository.CuentaRepository;
import com.banco.bankapi.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServicioCuenta {
    private final CuentaRepository cuentas;
    private final CuentaBancariaMapper mapper;
    private final UsuarioRepository usuarios;

    public ServicioCuenta(CuentaRepository cuentaRepository, CuentaBancariaMapper mapper, UsuarioRepository usuarios){
        this.cuentas = cuentaRepository;
        this.mapper = mapper;
        this.usuarios = usuarios;
    }

    public CuentaBancaria crearCuentaParaUsuario(int usuarioId){
        Usuario u = usuarios.findById(usuarioId)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado"));
        CuentaBancaria cuentaBancaria = new CuentaBancaria(0, u);
        cuentas.save(cuentaBancaria);
        return cuentaBancaria;
    }

    public CuentaBancaria buscarCuentaPorUsuario(Usuario usuario){
        return cuentas.findCuentaByUser(usuario)
                .orElseThrow(() -> new CuentaNoEncontradaException("Cuenta no encontrada"));
    }

    public CuentaBancaria findById(int id){
        return cuentas.findCuentaById(id)
                .orElseThrow(() -> new CuentaNoEncontradaException("Cuenta no encontrada"));
    }

    public void eliminarCuenta(int id){
        this.cuentas.delete(id);
    }

    // Implementacion de DTOS
    public List<CuentaBancariaDTO> getCuentasDTO(){
        return findAll().stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    public List<CuentaBancariaDetalleDTO> getCuentasDetalleDTO(){
        return findAll().stream().
                map(mapper::toDetalleDTO).collect(Collectors.toList());
    }

    public CuentaBancariaDTO getDTOById(int id){
        CuentaBancaria c = this.findById(id);
        return mapper.toDTO(c);
    }

    // Metodo findAll
    public List<CuentaBancaria> findAll(){
        return cuentas.findAll();
    }


}
