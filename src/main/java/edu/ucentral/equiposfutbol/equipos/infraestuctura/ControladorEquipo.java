package edu.ucentral.equiposfutbol.equipos.infraestuctura;

import edu.ucentral.equiposfutbol.equipos.aplicacion.ServicioEquipo;
import edu.ucentral.equiposfutbol.equipos.dominio.Equipo;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipos")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class ControladorEquipo {
    private ServicioEquipo servicioEquipo;

    @PostMapping("/")
    public Equipo crear(@RequestBody Equipo equipo){
        return servicioEquipo.crear(equipo);
    }

    @GetMapping("/")
    public List<Equipo> obtenerTodos(){
        return servicioEquipo.consultarTodos();
    }
}
