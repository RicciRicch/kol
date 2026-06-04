/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.repository.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import rs.ac.bg.fon.njtioc1.domain.Izdavac;
import rs.ac.bg.fon.njtioc1.domain.Knjiga;
import rs.ac.bg.fon.njtioc1.domain.Pisac;
import rs.ac.bg.fon.njtioc1.repository.KnjigaRepository;

/**
 *
 * @author ThinkPad
 */
@Repository("spring-jdbc")
public class SpringJDBCKnjigaRepository implements KnjigaRepository {

    private final JdbcTemplate jdbcTemp;

    public SpringJDBCKnjigaRepository(@Qualifier("createJDBCTemplate")JdbcTemplate jdbcTemp) {
        this.jdbcTemp = jdbcTemp;
    }

    @Override
    public Knjiga save(Knjiga k) {
        String sql = "INSERT INTO knjiga (naziv,datum_izdavanja,tiraz,pisac,izdavac) VALUES (?,?,?,?,?)";
        
        int rows = jdbcTemp.update(
                sql,
                k.getNaziv(),
                k.getDatumIzdavanja(),
                k.getTiraz(),
                k.getPisac().getId(),
                k.getIzdavac().getId()
                );
        
        if(rows > 0){
            System.out.println("[Spring-JDBC] Uspesno sacuvana knjiga:" + k);
            return k;
        }
        else{
            System.out.println("[Spring-JDBC] Greska prilikom save()");
            return null;
        }
    }

    @Override
    public void delete(Knjiga k) {
        String sql = "DELETE FROM knjiga WHERE id=?";
        
        int rows = jdbcTemp.update(sql,k.getId());
        
        if(rows > 0){
            System.out.println("[Spring-JDBC] Uspesno obrisana knjiga:" + k);
        }
        else{
            System.out.println("[Spring-JDBC] Greska prilikom delete()");
        }
        
    }

    @Override
    public List<Knjiga> findAll() {
        
        String sql = "SELECT k.id,k.naziv,k.datum_izdavanja,k.tiraz,p.id,p.ime,p.prezime,p.godiste,p.email,p.sifra,i.id,i.naziv,i.pib,i.maticni_broj,i.sediste FROM knjiga k JOIN pisac p ON k.pisac=p.id JOIN izdavac i ON k.izdavac=i.id";
        
        try{
            return jdbcTemp.query(sql,(rs,rsNum) -> {
                Knjiga k = new Knjiga();
                
                k.setId(rs.getLong("k.id"));
                k.setNaziv(rs.getString("k.naziv"));
                k.setDatumIzdavanja(rs.getDate("k.datum_izdavanja"));
                k.setTiraz(rs.getLong("k.tiraz"));
                
                Pisac p = new Pisac();
                p.setId(rs.getLong("p.id"));
                p.setIme(rs.getString("p.ime"));
                p.setPrezime(rs.getString("p.prezime"));
                p.setGodiste(rs.getLong("p.godiste"));
                p.setEmail(rs.getString("p.email"));
                p.setSifra(rs.getString("p.sifra"));
                
                k.setPisac(p);
                
                Izdavac i = new Izdavac();
                i.setId(rs.getLong("i.id"));
                i.setNaziv(rs.getString("i.naziv"));
                i.setPib(rs.getString("i.naziv"));
                i.setMaticniBroj(rs.getString("i.maticni_broj"));
                i.setSediste(rs.getString("i.sediste"));
                
                k.setIzdavac(i);
                
                
                return k;
            });
        }catch(Exception e){
            System.err.println("[Spring-JDBC] Doslo je do greske prilikom findAll()");
            e.printStackTrace();
            return new ArrayList<>();
        }
        
    }
    
}
