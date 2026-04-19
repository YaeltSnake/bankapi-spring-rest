package com.banco.bankapi.mapper;

import com.banco.bankapi.domain.Usuario;
import com.banco.bankapi.dto.UsuarioDTO;
import com.banco.bankapi.dto.UsuarioDetalleDTO;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public UsuarioDTO toDTO(Usuario user){
        return new UsuarioDTO(user.getNameUser());
    }

    public UsuarioDetalleDTO toDetalleDTO(Usuario user){
        return new UsuarioDetalleDTO(
                user.getID_USER(),
                user.getNameUser()
        );
    }

}
