package org.example.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import org.example.domain.Carro;

public class CarroDao implements ICarroDao{
    @Override
    public Carro inserirCarro(Carro carro) {
        EntityManagerFactory conn = Persistence.createEntityManagerFactory("exercicio");
        EntityManager manager = conn.createEntityManager();

        manager.getTransaction().begin();

        manager.persist(carro);

        manager.getTransaction().commit();

        manager.close();
        conn.close();

        return carro;

    }

    @Override
    public Carro buscarCarro(Long id) {
        EntityManagerFactory conn = Persistence.createEntityManagerFactory("exercicio");
        EntityManager manager = conn.createEntityManager();

        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM Carro c");
        sb.append("INNER JOIN Marca m on m.id = c.marca");
        sb.append("INNER JOIN Acessorio a on a.id = c.acessorios[0].id");
        sb.append("WHERE c.id = :id");

        manager.getTransaction().begin();

        TypedQuery<Carro> querry =manager.createQuery(sb.toString(), Carro.class);
        querry.setParameter("id", id);
        Carro carro = querry.getSingleResult();
        manager.getTransaction().commit();

        manager.close();
        conn.close();

        return carro;

    }

    @Override
    public Carro removerCarro(Carro carro) {
        EntityManagerFactory conn = Persistence.createEntityManagerFactory("exercicio");
        EntityManager manager = conn.createEntityManager();

        manager.getTransaction().begin();

        manager.remove(carro);

        manager.getTransaction().commit();

        manager.close();
        conn.close();

        return carro;
    }
}
