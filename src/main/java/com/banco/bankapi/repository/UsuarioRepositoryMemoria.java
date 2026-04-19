package com.banco.bankapi.repository;

import com.banco.bankapi.domain.Usuario;
import com.banco.bankapi.exception.UsuarioNoEncontradoException;
import org.apache.catalina.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepositoryMemoria implements UsuarioRepository{
    private final List<Usuario> usuarios;

    public UsuarioRepositoryMemoria() {
        this.usuarios = new ArrayList<>();
    }

    @Override
    public void save(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public Optional<Usuario> findByUserName(String nameUser) {
        for (Usuario u : usuarios){
            if (u.getNameUser().equals(nameUser)){
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Usuario> findById(int idUser) {
        for (Usuario u: usuarios){
            if (u.getID_USER() == idUser){
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Usuario> findAll() {
        return new ArrayList<>(usuarios);
    }

    @Override
    public void delete(int id) {
        Usuario u = findById(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado"));
        usuarios.remove(u);
    }

    @Override
    public Optional<Usuario> findByUsernameAndPassword(String name, String pass) {
        for (Usuario u : usuarios){
            if(u.getNameUser().equals(name) && u.getPassUser().equals(pass)){
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }
}
