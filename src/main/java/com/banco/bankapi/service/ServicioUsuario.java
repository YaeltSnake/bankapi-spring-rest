package com.banco.bankapi.service;
import com.banco.bankapi.domain.Usuario;
import com.banco.bankapi.dto.UsuarioDTO;
import com.banco.bankapi.dto.UsuarioDetalleDTO;
import com.banco.bankapi.exception.UsuarioDuplicadoException;
import com.banco.bankapi.exception.UsuarioNoEncontradoException;
import com.banco.bankapi.mapper.UsuarioMapper;
import com.banco.bankapi.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServicioUsuario {
    private final UsuarioRepository usuarios;
    private final UsuarioMapper mapper;

    public ServicioUsuario(UsuarioRepository usuarioRepository, UsuarioMapper mapper){
        this.usuarios = usuarioRepository;
        this.mapper = mapper;
    }


    public Usuario crearUsuario(String nombre, int edad, String passUser){
        if (usuarios.findByUserName(nombre).isPresent()){
            throw new UsuarioDuplicadoException("Nombre de usuario ya ocupado");
        }

        Usuario u = new Usuario(nombre, passUser, edad);
        usuarios.save(u);
        return u;
    }

    public Usuario findById(int id){
        return usuarios.findById(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado"));
    }

    public Usuario autenticarUsuario(String nombre, String passUser){
        return usuarios.findByUsernameAndPassword(nombre, passUser)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado"));
    }

    public void eliminarUsuario(int id){
        usuarios.delete(id);
    }

    // Implementacion de los DTOs
    public List<UsuarioDTO> getUsuariosDTO(){
        return usuarios.findAll()
                .stream().map(mapper::toDTO)
                .collect(Collectors.toList());

    }

    public List<UsuarioDetalleDTO> getUsuariosDetalleDTO(){
        return usuarios.findAll()
                .stream().map(mapper::toDetalleDTO)
                .collect(Collectors.toList());
    }

    public UsuarioDetalleDTO findDetallesById(int id){
        Usuario u = findById(id);
        return mapper.toDetalleDTO(u);
    }



    public List<Usuario> findAll(){
        return usuarios.findAll();
    }

}
