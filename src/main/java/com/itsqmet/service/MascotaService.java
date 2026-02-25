package com.itsqmet.service;

import com.itsqmet.Repository.MascotaRepository;
import com.itsqmet.Repository.UsuarioRepository;
import com.itsqmet.entity.Mascota;
import com.itsqmet.entity.Usuario;
import com.itsqmet.role.Rol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    //LEER
    public List<Mascota> mostrarMascota(){
        return mascotaRepository.findAll();
    }

    //BUSCAR POR ID - SELECT * FROM USUARIOS WHERE ID
    public Optional<Mascota> buscarMascotaById(Long id){
        return mascotaRepository.findById(id);
    }

    //GUARDAR INSERT INTO USUARIO() VALUES()
    public Mascota guardarMascota(Mascota mascota){
             return mascotaRepository.save(mascota);
    }

    //ACTUALIZAR UPDATE USUARIOS SET NOMBRE= ... WHERE ID= ...
    public Mascota actualizarMascota(Long id, Mascota mascota){
        Mascota mascotaExistente = buscarMascotaById((id))
                .orElseThrow(()-> new RuntimeException("Mascota no encontrada"));
        mascotaExistente.setNombre(mascota.getNombre());
        mascotaExistente.setEspecie(mascota.getEspecie());
        mascotaExistente.setEdad(mascota.getEdad());


        return mascotaRepository.save(mascotaExistente);
    }

    //ELIMINAR FROM USUARIOS WHERE ID = ...
    public void eliminarMascota(Long id ){
        Mascota mascotaEliminar = buscarMascotaById(id)
                .orElseThrow(()-> new RuntimeException("Mascota no exite"));
        mascotaRepository.delete(mascotaEliminar);
    }
}
