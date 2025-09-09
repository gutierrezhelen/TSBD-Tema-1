package com.helensystem.Actividad.Controller;

import com.helensystem.Actividad.Entidad.Habito;
import com.helensystem.Actividad.Repository.HabitoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habitos")
public class HabitoController {

    @Autowired
    private HabitoRepository habitoRepository;

    // Obtener todos los hábitos
    @GetMapping
    public List<Habito> getAllHabitos() {
        return habitoRepository.findAll();
    }

    // Crear un nuevo hábito
    @PostMapping
    public Habito createHabito(@RequestBody Habito habito) {
        return habitoRepository.save(habito);
    }

    // Obtener un hábito por ID
    @GetMapping("/{id}")
    public ResponseEntity<Habito> getHabitoById(@PathVariable Long id) {
        return habitoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Actualizar un hábito
    @PutMapping("/{id}")
    public ResponseEntity<Habito> updateHabito(@PathVariable Long id, @RequestBody Habito habitoDetalles) {
        return habitoRepository.findById(id).map(habito -> {
            habito.setNombre(habitoDetalles.getNombre());
            habito.setDescripcion(habitoDetalles.getDescripcion());
            habito.setFrecuencia(habitoDetalles.getFrecuencia());
            habito.setCompletado(habitoDetalles.isCompletado());
            Habito actualizado = habitoRepository.save(habito);
            return ResponseEntity.ok(actualizado);
        }).orElse(ResponseEntity.notFound().build());
    }

    // Eliminar un hábito
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteHabito(@PathVariable Long id) {
        if (habitoRepository.existsById(id)) {
            habitoRepository.deleteById(id);
            return ResponseEntity.ok("Hábito eliminado con éxito");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
