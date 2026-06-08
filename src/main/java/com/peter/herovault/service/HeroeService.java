package com.peter.herovault.service;

import com.peter.herovault.entity.Heroe;
import com.peter.herovault.repository.HeroeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service // Indica que esta clase es un servicio de Spring
public class HeroeService { // Contiene la lógica de negocio para gestionar héroes con los metodos
                            // proporcionados por JPA Repository

    private final HeroeRepository heroeRepository;

    public HeroeService(HeroeRepository heroeRepository) {
        this.heroeRepository = heroeRepository;
    }

    public List<Heroe> obtenerTodos() {
        return heroeRepository.findAll();
    }

    public Optional<Heroe> buscarPorId(Long id) {
        return heroeRepository.findById(id);
    }

    public Heroe crear(Heroe heroe) {
        validarNivel(heroe);
        return heroeRepository.save(heroe);
    }

    public Optional<Heroe> actualizar(Long id, Heroe datos) { // El método actualizar recibe un ID y un objeto Heroe con
                                                              // los datos actualizados. Primero valida el nivel del
                                                              // héroe,
        // luego busca el héroe existente por ID. Si lo encuentra, actualiza sus campos
        // con los nuevos datos y lo guarda en la base de datos. Si no lo encuentra,
        // devuelve un Optional vacío.
        validarNivel(datos);

        return heroeRepository.findById(id).map(heroe -> {
            heroe.setAlias(datos.getAlias());
            heroe.setNombreReal(datos.getNombreReal());
            heroe.setPoder(datos.getPoder());
            heroe.setNivel(datos.getNivel());
            heroe.setEnMision(datos.getEnMision());
            return heroeRepository.save(heroe);
        });
    }

    public void eliminar(Long id) {
        heroeRepository.deleteById(id);
    }

    public List<Heroe> listarEnMision() {
        return heroeRepository.findByEnMisionTrue();
    }

    private void validarNivel(Heroe heroe) {
        if (heroe.getNivel() == null || heroe.getNivel() < 1 || heroe.getNivel() > 10) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nivel debe estar entre 1 y 10");
        }
    }
}