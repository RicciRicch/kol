/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import rs.ac.bg.fon.njtioc1.domain.Knjiga;
import rs.ac.bg.fon.njtioc1.repository.KnjigaRepository;

/**
 *
 * @author ThinkPad
 */
@Repository("jpa")
public class JPAKnjigaRepository implements KnjigaRepository {

    private final EntityManagerFactory emf;

    @Autowired
    public JPAKnjigaRepository(@Qualifier("createEntityManagerFactory") EntityManagerFactory emf) {
        this.emf = emf;
    }

    @Override
    public Knjiga save(Knjiga k) {

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(k);

            em.getTransaction().commit();
            System.out.println("[JPA] Uspesno sacuvana knjiga: " + k);
            return k;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("[JPA] Doslo je do greske prilikom save()");
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }

    }

    @Override
    public void delete(Knjiga k) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Knjiga managed = em.find(Knjiga.class, k.getId());

            if (managed != null) {
                em.remove(managed);
            } else {
                System.out.println("[JPA] Data knjiga ne postoji u bazi podataka:" + k);
            }

            em.getTransaction().commit();
            System.out.println("[JPA] Uspesno obrisana knjiga: " + k);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("[JPA] Doslo je do greske prilikom delete()");
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Knjiga> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createNamedQuery("Knjiga.findAll",Knjiga.class).getResultList();
        } catch (Exception e) {
            System.err.println("[JPA] Doslo je do greske prilikom findAll()");
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

}
