package com.peter.herovault.controller;

import com.peter.herovault.entity.Heroe;
import com.peter.herovault.service.HeroeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Indica que esta clase es un controlador REST
@RequestMapping("/api/heroes") // Define la ruta base para todas las solicitudes a este controlador
public class HeroeController { // esta clase maneja las solicitudes HTTP relacionadas con los héroes y delega
                               // la lógica de negocio al servicio HeroeService

    private final HeroeService heroeService;

    public HeroeController(HeroeService heroeService) {
        this.heroeService = heroeService; // Inyección de dependencias del servicio HeroeService a través del
                                          // constructor
    }

    @GetMapping
    public List<Heroe> obtenerTodos() {
        return heroeService.obtenerTodos();
    }

    @GetMapping("/en-mision") // Define una ruta específica para listar solo los héroes que están en misión
    public List<Heroe> listarEnMision() {
        return heroeService.listarEnMision();
    }

    @GetMapping("/{id}") // Define una ruta con un parámetro de ruta para buscar un héroe por su ID
    public ResponseEntity<Heroe> buscarPorId(@PathVariable Long id) { // PathVariable indica que el valor del ID se
                                                                      // extrae de la URL
        return heroeService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Heroe> crear(@RequestBody Heroe heroe) {
        Heroe creado = heroeService.crear(heroe);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Heroe> actualizar(@PathVariable Long id, @RequestBody Heroe heroe) {
        return heroeService.actualizar(id, heroe)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        heroeService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
