/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.converter.impl;

import rs.ac.bg.fon.njtioc1.converter.Converter;
import rs.ac.bg.fon.njtioc1.domain.Izdavac;
import rs.ac.bg.fon.njtioc1.domain.Knjiga;
import rs.ac.bg.fon.njtioc1.domain.Pisac;
import rs.ac.bg.fon.njtioc1.dto.KnjigaDto;

/**
 *
 * @author ThinkPad
 */
public class KnjigaConverter implements Converter<KnjigaDto, Knjiga>{

    @Override
    public Knjiga toEntity(KnjigaDto dto) {
        
        if(dto == null) return null;
        
        Knjiga k = new Knjiga();
        k.setId(dto.getId());
        k.setNaziv(dto.getNaziv());
        k.setDatumIzdavanja(dto.getDatum_izdavanja());
        k.setTiraz(dto.getTiraz());
        
        Pisac p = new Pisac();
        p.setId(dto.getIdPisac());
        k.setPisac(p);
        
        Izdavac i = new Izdavac();
        i.setId(dto.getIdIzdavac());
        k.setIzdavac(i);
        
        return k;
    }

    @Override
    public KnjigaDto toDto(Knjiga entity) {
        
        if(entity == null) return null;
        
        KnjigaDto dto = new KnjigaDto();
        dto.setId(entity.getId());
        dto.setNaziv(entity.getNaziv());
        dto.setTiraz(dto.getTiraz());
        dto.setDatum_izdavanja(entity.getDatumIzdavanja());
        
        if(entity.getPisac() != null){
            dto.setIdPisac(entity.getPisac().getId());
        }
        
        if(entity.getIzdavac() != null){
            dto.setIdIzdavac(entity.getIzdavac().getId());
        }
        
        return dto;
        
    }
    
}
