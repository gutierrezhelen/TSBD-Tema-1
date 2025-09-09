package com.helensystems.Tienda.Controller;

import com.helensystems.Tienda.Entidad.Zapato;
import com.helensystems.Tienda.Repository.ZapatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zapatos")
public class ZapatoController {

    @Autowired
    private ZapatoRepository zapatoRepository;

    // Obtener todos los zapatos
    @GetMapping
    public List<Zapato> getAllZapatos() {
        return zapatoRepository.findAll();
    }

    // Crear un zapato
    @PostMapping
    public Zapato createZapato(@RequestBody Zapato zapato) {
        return zapatoRepository.save(zapato);
    }

    // Obtener un zapato por ID
    @GetMapping("/{id}")
    public Zapato getZapatoById(@PathVariable Long id) {
        return zapatoRepository.findById(id).orElse(null);
    }

    // Actualizar zapato
    @PutMapping("/{id}")
    public Zapato updateZapato(@PathVariable Long id, @RequestBody Zapato zapatoDetalles) {
        Zapato zapato = zapatoRepository.findById(id).orElse(null);
        if (zapato != null) {
            zapato.setModelo(zapatoDetalles.getModelo());
            zapato.setMarca(zapatoDetalles.getMarca());
            zapato.setPrecio(zapatoDetalles.getPrecio());
            zapato.setTalla(zapatoDetalles.getTalla());
            zapato.setStock(zapatoDetalles.getStock());
            return zapatoRepository.save(zapato);
        }
        return null;
    }

    // Eliminar zapato
    @DeleteMapping("/{id}")
    public String deleteZapato(@PathVariable Long id) {
        zapatoRepository.deleteById(id);
        return "Zapato eliminado con éxito";
    }
}
