package edu.ucentral.equiposfutbol.equipos.dominio;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioEquipo extends JpaRepository<Equipo, Long> {
}
