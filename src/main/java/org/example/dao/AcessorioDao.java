package org.example.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import org.example.domain.Acessorio;

public class AcessorioDao implements IAcessorioDao{

    @Override
    public Acessorio inserirAcessorio(Acessorio acessorio) {
        EntityManagerFactory conn = Persistence.createEntityManagerFactory("exercicio");
        EntityManager manager = conn.createEntityManager();

        manager.getTransaction().begin();

        manager.persist(acessorio);

        manager.getTransaction().commit();

        manager.close();
        conn.close();
        return acessorio;
    }

    @Override
    public Acessorio buscarAcessorio(Long id) {
        EntityManagerFactory conn = Persistence.createEntityManagerFactory("exercicio");
        EntityManager manager = conn.createEntityManager();

        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM Acessorio a");
        sb.append("WHERE a.id = :id");

        manager.getTransaction().begin();

        TypedQuery<Acessorio> query = manager.createQuery(sb.toString(), Acessorio.class);
        query.setParameter("id", id);
        Acessorio acessorio = query.getSingleResult();

        manager.getTransaction().commit();

        manager.close();
        conn.close();

        return acessorio;

    }

    @Override
    public Acessorio removerAcessorio(Acessorio acessorio) {
        EntityManagerFactory conn = Persistence.createEntityManagerFactory("exercicio");
        EntityManager manager = conn.createEntityManager();

        manager.getTransaction().begin();

        manager.remove(acessorio);

        manager.getTransaction().commit();

        manager.close();
        conn.close();

        return acessorio;
    }
}
