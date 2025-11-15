package org.example.dao;

import org.example.domain.Carro;
import org.example.domain.Marca;

public interface IMarcaDao {
    Marca inserirMarca(Marca marca);
    Marca buscarMarca(Long id);
    Marca removerMarca(Marca marca);
}
