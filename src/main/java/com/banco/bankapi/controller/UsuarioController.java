package com.banco.bankapi.controller;


import com.banco.bankapi.controller.request.AutenticarUsuarioRequest;
import com.banco.bankapi.controller.request.NuevoUsuarioRequest;
import com.banco.bankapi.domain.Usuario;
import com.banco.bankapi.dto.LoginResponse;
import com.banco.bankapi.dto.UsuarioDTO;
import com.banco.bankapi.dto.UsuarioDetalleDTO;
import com.banco.bankapi.mapper.UsuarioMapper;
import com.banco.bankapi.service.ServicioUsuario;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


// Que fue lo que hicimos?
// Agregamos metodos de Spring en TransaccionController
// separamos los request en una carpeta aparte
// Creamos una clase para UsuarioController
// Implementamos un metodo en UsuarioController


// ¿Que nos hace falta?
// Diseñar DTOs para los datos de Usuario/Cuenta
// Crear Mappers para implementar mas facilmente los DTOs de Usuario/Cuenta
// Ejemplos DTO de Usuario:
// UsuarioResponseDTO, UsuarioCreateRequestDTO, UsuarioDetalleDTO
// Creamos UsuarioMapper, UsuarioDTO(basicos)
// implementamos en el service de usuario el DTO
// implementamos en el service el metodo de findAll
// DI en el constructor de ServicioUsuario mapper + implementacion del DTO
// creacion de UsuarioMapper
// se modifico services/controllers, mappers, DTO, subirlos a Chat


// corregir detalles que nos marco chat
// pasarle la clase completa para la correccion de errores
// implementar los metodos faltantes del service
// Login Response investigar en que parte va

// Pasar clases de ExceptionHandler, service(User), Controller(User)
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final ServicioUsuario service;
    private final UsuarioMapper mapper;

    public UsuarioController(ServicioUsuario service, UsuarioMapper mapper){
        this.service = service;
        this.mapper = mapper;
    }

    // cambiar edpoint a /usuarios/
    @GetMapping
    public List<UsuarioDTO> getAll(){
        return service.getUsuariosDTO();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDetalleDTO> getById(@PathVariable int id){
        UsuarioDetalleDTO dto = service.findDetallesById(id);
        return ResponseEntity.ok(dto);
    }


    @PostMapping("/crear")
    public ResponseEntity<UsuarioDTO> crear(@Valid @RequestBody NuevoUsuarioRequest request){
        Usuario u = service.crearUsuario(
                request.getNombre(),
                request.getEdad(),
                request.getPassword()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(mapper.toDTO(u));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> autenticar(@Valid @RequestBody AutenticarUsuarioRequest request){
        Usuario u = service.autenticarUsuario(
                request.getNombre(),
                request.getPassword()
        );
        return ResponseEntity.ok(
                new LoginResponse(u.getNameUser(), "Login exitoso")
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id){
        service.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
