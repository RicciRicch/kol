/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.repository.impl;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import rs.ac.bg.fon.njtioc1.domain.Knjiga;
import rs.ac.bg.fon.njtioc1.repository.KnjigaRepository;

/**
 *
 * @author ThinkPad
 */
@Repository("hibernate")
public class KnjigaHibernateRepository implements KnjigaRepository {

    private final SessionFactory sf;

    @Autowired
    public KnjigaHibernateRepository(@Qualifier("createSessionFactory")SessionFactory sf) {
        this.sf = sf;
    }

    @Override
    public Knjiga save(Knjiga k) {
        Session s = sf.openSession();

        try {
            s.beginTransaction();

            s.persist(k);

            s.getTransaction().commit();
            System.out.println("[Hibernate] Knjiga je uspesno sacuvana: " + k);
            return k;
        } catch (Exception e) {
            if (s.getTransaction().isActive()) {
                s.getTransaction().rollback();
            }
            System.err.println("[Hibernate] Greska prilikom save()");
            e.printStackTrace();
            return null;
        } finally {
            s.close();
        }
    }

    @Override
    public void delete(Knjiga k) {

        Session s = sf.openSession();

        try {
            s.beginTransaction();

            Knjiga managed = s.find(Knjiga.class, k.getId());
            
            if(managed != null){
                s.remove(managed);
                System.out.println("[Hibernate] Knjiga je uspesno obrisana: " + k);
            }
            else{
                System.err.println("[Hibernate] Navedena knjiga sa id=" + k.getId() +" ne postoji u bazi podataka!");
            }

            s.getTransaction().commit();
        } catch (Exception e) {
            if (s.getTransaction().isActive()) {
                s.getTransaction().rollback();
            }
            System.err.println("[Hibernate] Greska prilikom delete()");
            e.printStackTrace();
        } finally {
            s.close();
        }
    }

    @Override
    public List<Knjiga> findAll() {
        
        Session s = sf.openSession();
        
        try {
            return s.createNamedQuery("Knjiga.findAll", Knjiga.class).getResultList();
        } catch (Exception e) {
            System.err.println("[Hibernate] Greska prilikom findAll()");
            e.printStackTrace();
            return new ArrayList<>();
        }finally{
            s.close();
        }
    }

}
