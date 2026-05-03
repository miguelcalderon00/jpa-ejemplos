package com.ups.jpa;

import com.ups.jpa.entidad.Estudiante;
import com.ups.jpa.persistencia.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEntityManager();

        // INSERTAR
        em.getTransaction().begin();
        Estudiante est = new Estudiante("Miguel", "miguel@email.com");
        em.persist(est);
        em.getTransaction().commit();

        // CONSULTAR
        List<Estudiante> lista = em.createQuery(
                "SELECT e FROM Estudiante e", Estudiante.class)
                .getResultList();

        System.out.println("Lista de estudiantes:");
        for (Estudiante e : lista) {
            System.out.println(e.getId() + " - " + e.getNombre());
        }

        em.close();
    }
}