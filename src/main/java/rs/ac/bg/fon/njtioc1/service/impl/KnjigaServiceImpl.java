/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import rs.ac.bg.fon.njtioc1.converter.impl.KnjigaConverter;
import rs.ac.bg.fon.njtioc1.domain.Knjiga;
import rs.ac.bg.fon.njtioc1.dto.KnjigaDto;
import rs.ac.bg.fon.njtioc1.exception.KnjigaDoesNotExistException;
import rs.ac.bg.fon.njtioc1.exception.KnjigaExistException;
import rs.ac.bg.fon.njtioc1.repository.KnjigaRepository;
import rs.ac.bg.fon.njtioc1.service.KnjigaService;

/**
 *
 * @author ThinkPad
 */
public class KnjigaServiceImpl implements KnjigaService {

    private final KnjigaRepository repo;
    private KnjigaConverter converter = new KnjigaConverter();

    @Autowired
    public KnjigaServiceImpl(KnjigaRepository repo) {
        this.repo = repo;
    }

    @Override
    public KnjigaDto save(KnjigaDto k) throws KnjigaExistException {

        List<Knjiga> lista = repo.findAll();

        for (Knjiga knjiga : lista) {
            if (knjiga.getNaziv().equalsIgnoreCase(k.getNaziv())) {
                throw new KnjigaExistException("Knjiga sa nazivom *" + k.getNaziv() + "* vec postoji!");
            }
        }

        Knjiga knjiga = repo.save(converter.toEntity(k));
        return converter.toDto(knjiga);

    }

    @Override
    public void delete(KnjigaDto k) throws KnjigaDoesNotExistException {

        List<Knjiga> lista = repo.findAll();

        boolean postoji = false;
        
        for (Knjiga knjiga : lista) {
            if (knjiga.getNaziv().equalsIgnoreCase(k.getNaziv()) && knjiga.getId() == k.getId()) {
                postoji=true;
            }
        }
        
        if(postoji){
            repo.delete(converter.toEntity(k));
        }else{
            throw new KnjigaDoesNotExistException("Knjiga sa nazivom *" + k.getNaziv() + "* ne postoji!");
        }

    }

}
