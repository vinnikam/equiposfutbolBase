package edu.ucentral.equiposfutbol.equipos.aplicacion;

import edu.ucentral.equiposfutbol.equipos.dominio.Equipo;
import edu.ucentral.equiposfutbol.equipos.dominio.RepositorioEquipo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ServicioEquipo {
    private RepositorioEquipo repositorioEquipo;

    public Equipo crear(Equipo equipo) {
        return this.repositorioEquipo.save(equipo);
    }
    public List<Equipo> consultarTodos() {
        return this.repositorioEquipo.findAll();
    }

}
