package com.banco.bankapi.controller;

import com.banco.bankapi.controller.request.CrearCuentaRequest;
import com.banco.bankapi.domain.CuentaBancaria;
import com.banco.bankapi.dto.CuentaBancariaDTO;
import com.banco.bankapi.mapper.CuentaBancariaMapper;
import com.banco.bankapi.service.ServicioCuenta;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
public class CuentaBancariaController {

    private final ServicioCuenta service;
    private final CuentaBancariaMapper mapper;

    public CuentaBancariaController(ServicioCuenta service, CuentaBancariaMapper mapper){
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<CuentaBancariaDTO> getAll(){
        return service.getCuentasDTO();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuentaBancariaDTO> getById(@PathVariable int id){
        return ResponseEntity.ok(service.getDTOById(id));
    }

    @PostMapping("/crear")
    public ResponseEntity<CuentaBancariaDTO> crearCuenta(@Valid @RequestBody CrearCuentaRequest request){
        CuentaBancaria cuenta = service.crearCuentaParaUsuario(request.getUsuarioId());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(mapper.toDTO(cuenta));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id){
        service.eliminarCuenta(id);
        return ResponseEntity.noContent().build();
    }


}
