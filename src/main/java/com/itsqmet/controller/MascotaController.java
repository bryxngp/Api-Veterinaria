package com.itsqmet.controller;

import com.itsqmet.entity.Mascota;
import com.itsqmet.entity.Usuario;
import com.itsqmet.service.MascotaService;
import com.itsqmet.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mascotas")

public class MascotaController {

    @Autowired
    private MascotaService mascotaService;

    @GetMapping
    public List<Mascota> getMascota() {
        return mascotaService.mostrarMascota();
    }

    //GUARDAR
    @PostMapping("/guardarMascota")
    public Mascota postMascota(@RequestBody Mascota mascota) {
        return mascotaService.guardarMascota(mascota);
    }

    //ACTUALIZAR
    @PutMapping("/{id}")
    public Mascota putMascota(@PathVariable Long id, @RequestBody Mascota mascota) {
        return mascotaService.actualizarMascota(id, mascota);
    }

    //ELIMINAR
    @DeleteMapping("/{id}")
    public void deleteMascota(@PathVariable Long id) {
        mascotaService.eliminarMascota(id);

    }

    //BUSCAR POR ID
    @GetMapping("/{id}")
    public Mascota getMascotaById(@PathVariable Long id) {
        return mascotaService.buscarMascotaById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
    }

}
