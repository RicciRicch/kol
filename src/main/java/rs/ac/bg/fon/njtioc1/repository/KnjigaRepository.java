/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.repository;

import java.util.List;
import rs.ac.bg.fon.njtioc1.domain.Knjiga;

/**
 *
 * @author ThinkPad
 */
public interface KnjigaRepository {
    Knjiga save(Knjiga k);
    void delete(Knjiga k);
    List<Knjiga> findAll();
}
