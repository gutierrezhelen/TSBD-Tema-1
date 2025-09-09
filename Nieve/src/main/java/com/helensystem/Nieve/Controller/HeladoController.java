package com.helensystem.Nieve.Controller;

import com.helensystem.Nieve.Entidad.Helado;
import com.helensystem.Nieve.Repository.HeladoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/helados")
public class HeladoController {

    @Autowired
    private HeladoRepository heladoRepository;

    // Obtener todos los helados
    @GetMapping
    public List<Helado> getAllHelados() {
        return heladoRepository.findAll();
    }

    // Crear un helado
    @PostMapping
    public Helado createHelado(@RequestBody Helado helado) {
        return heladoRepository.save(helado);
    }

    // Obtener un helado por ID
    @GetMapping("/{id}")
    public Helado getHeladoById(@PathVariable String id) {
        return heladoRepository.findById(id).orElse(null);
    }

    // Actualizar un helado
    @PutMapping("/{id}")
    public Helado updateHelado(@PathVariable String id, @RequestBody Helado heladoDetalles) {
        Helado helado = heladoRepository.findById(id).orElse(null);
        if (helado != null) {
            helado.setSabor(heladoDetalles.getSabor());
            helado.setTipo(heladoDetalles.getTipo());
            helado.setPrecio(heladoDetalles.getPrecio());
            helado.setStock(heladoDetalles.getStock());
            return heladoRepository.save(helado);
        }
        return null;
    }

    // Eliminar un helado
    @DeleteMapping("/{id}")
    public String deleteHelado(@PathVariable String id) {
        heladoRepository.deleteById(id);
        return "Helado eliminado con éxito";
    }
}
