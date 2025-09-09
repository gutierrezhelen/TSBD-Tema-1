package com.helensystems.Tienda.Repository;

import com.helensystems.Tienda.Entidad.Zapato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ZapatoRepository extends JpaRepository<Zapato, Long> {
}

