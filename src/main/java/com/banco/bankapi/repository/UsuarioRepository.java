package com.banco.bankapi.repository;

import com.banco.bankapi.domain.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    // guardar,encontrarpor nombre,todos los usuarios, borrar

    void save(Usuario usuario);

    Optional<Usuario> findByUserName(String nameUser);

    Optional<Usuario> findById(int idUser);

    List<Usuario> findAll();

    void delete(int id);

    Optional<Usuario> findByUsernameAndPassword(String name, String pass);

}
