package org.example.dao;

import org.example.domain.Carro;

public interface ICarroDao {
    Carro inserirCarro(Carro carro);
    Carro buscarCarro(Long id);
    Carro removerCarro(Carro carro);
}
