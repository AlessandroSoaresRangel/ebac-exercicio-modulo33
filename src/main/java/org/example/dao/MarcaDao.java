package org.example.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import org.example.domain.Marca;

public class MarcaDao implements IMarcaDao{
    @Override
    public Marca inserirMarca(Marca marca) {
        EntityManagerFactory conn = Persistence.createEntityManagerFactory("exercicio");
        EntityManager manager = conn.createEntityManager();

        manager.getTransaction().begin();

        manager.persist(marca);

        manager.getTransaction().commit();

        manager.close();
        conn.close();

        return marca;
    }

    @Override
    public Marca buscarMarca(Long id) {
        EntityManagerFactory conn = Persistence.createEntityManagerFactory("exercicio");
        EntityManager manager = conn.createEntityManager();

        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM Marca m");
        sb.append("WHERE m.id = :id");

        manager.getTransaction().begin();
        TypedQuery<Marca> query = manager.createQuery(sb.toString(), Marca.class);
        query.setParameter("id", id);

        Marca marca = query.getSingleResult();

        manager.getTransaction().commit();

        manager.close();
        conn.close();
        return marca;

    }

    @Override
    public Marca removerMarca(Marca marca) {
        EntityManagerFactory conn = Persistence.createEntityManagerFactory("exercicio");
        EntityManager manager = conn.createEntityManager();

        manager.getTransaction().begin();

        manager.remove(marca);

        manager.getTransaction().commit();

        manager.close();
        conn.close();

        return marca;

    }
}
