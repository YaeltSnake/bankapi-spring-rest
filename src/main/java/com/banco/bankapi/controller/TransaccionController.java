package com.banco.bankapi.controller;

import com.banco.bankapi.controller.request.DepositoRequest;
import com.banco.bankapi.controller.request.RetiroRequest;
import com.banco.bankapi.controller.request.TransferenciaRequest;
import com.banco.bankapi.dto.TransaccionDTO;
import com.banco.bankapi.service.TransaccionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transacciones")
public class TransaccionController {

    private final TransaccionService service;

    public TransaccionController(TransaccionService service){
        this.service = service;
    }

    @GetMapping
    public List<TransaccionDTO> getAll(){
        return service.getTransaccionesDTO();
    }

    // Agregar metodo en cuentaBancaria para ver nombre de Usuario y Saldo
    @PostMapping("/deposito")
    public ResponseEntity<TransaccionDTO> depositar(@Valid @RequestBody DepositoRequest request){
        TransaccionDTO dto = service.depositar(request.getCuentaId(), request.getMonto());
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PostMapping("/retiro")
    public ResponseEntity<TransaccionDTO> retirar(@Valid @RequestBody RetiroRequest request){
        TransaccionDTO dto = service.retirar(request.getCuentaId(), request.getMonto());
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PostMapping("/transferencia")
    public ResponseEntity<TransaccionDTO> transferir(@Valid @RequestBody TransferenciaRequest request){
        TransaccionDTO dto = service.transferir(request.getIdOrigen(),
                           request.getIdDestino(),
                           request.getMonto());
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

}


