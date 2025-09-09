package com.helensystem.Nieve.Repository;

import com.helensystem.Nieve.Entidad.Helado;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HeladoRepository extends MongoRepository<Helado, String> {
}

