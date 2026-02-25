package com.itsqmet.service;

import com.itsqmet.Repository.UsuarioRepository;
import com.itsqmet.entity.Usuario;
import com.itsqmet.role.Rol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    //LEER -SELECT
    public List<Usuario> mostrarUsuarios(){
        return usuarioRepository.findAll();
    }

    //BUSCAR POR ID - SELECT * FROM USUARIOS WHERE ID
    public Optional<Usuario> buscarUsuarioById(Long id){
        return usuarioRepository.findById(id);
    }

    //GUARDAR INSERT INTO USUARIO() VALUES()
    public Usuario guardarUsuario(Usuario usuario){
        String passwordEncriptada = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passwordEncriptada);
        usuario.setRol(Rol.ROLE_VETERINARIO);

        return usuarioRepository.save(usuario);
    }

    //ACTUALIZAR UPDATE USUARIOS SET NOMBRE= ... WHERE ID= ...
    public Usuario actualizarUsuario(Long id, Usuario usuario){
        Usuario usuarioExistente = buscarUsuarioById((id))
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
        usuarioExistente.setNombre(usuario.getNombre());
        usuarioExistente.setEmail(usuario.getEmail());
        usuarioExistente.setRol(usuario.getRol());

        if (usuario.getPassword()!=null && !usuario.getPassword().equals(usuarioExistente.getPassword())){
            usuarioExistente.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        return usuarioRepository.save(usuarioExistente);
    }

    //ELIMINAR FROM USUARIOS WHERE ID = ...
    public void eliminarUsuario(Long id ){
        Usuario usuarioEliminar = buscarUsuarioById(id)
                .orElseThrow(()-> new RuntimeException("Usuario no exite"));
        usuarioRepository.delete(usuarioEliminar);
    }

    //AUTENTOCACION
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(()-> new UsernameNotFoundException("Usuario no encontrado"));

        //METOO BUILDEN PRA CONSTRUIR EL OBJETO
        return User.builder()
                .username(usuario.getEmail())
                .password(usuario.getPassword())
                .authorities(usuario.getRol().name())
                .build();

    }
}
