package org.example.dao;

import org.example.domain.Acessorio;
import org.example.domain.Carro;

public interface IAcessorioDao {
    Acessorio inserirAcessorio(Acessorio acessorio);
    Acessorio buscarAcessorio(Long id);
    Acessorio removerAcessorio(Acessorio acessorio);
}
