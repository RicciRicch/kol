/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.dto;

import java.util.Date;

/**
 *
 * @author ThinkPad
 */
public class KnjigaDto {
    private Long id;
    private String naziv;
    private Long tiraz;
    private Date datum_izdavanja;
    private Long idPisac;
    private Long idIzdavac;

    public KnjigaDto() {
    }

    public KnjigaDto(Long id, String naziv, Long tiraz, Date datum_izdavanja, Long idPisac, Long idIzdavac) {
        this.id = id;
        this.naziv = naziv;
        this.tiraz = tiraz;
        this.datum_izdavanja = datum_izdavanja;
        this.idPisac = idPisac;
        this.idIzdavac = idIzdavac;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Long getTiraz() {
        return tiraz;
    }

    public void setTiraz(Long tiraz) {
        this.tiraz = tiraz;
    }

    public Date getDatum_izdavanja() {
        return datum_izdavanja;
    }

    public void setDatum_izdavanja(Date datum_izdavanja) {
        this.datum_izdavanja = datum_izdavanja;
    }

    public Long getIdPisac() {
        return idPisac;
    }

    public void setIdPisac(Long idPisac) {
        this.idPisac = idPisac;
    }

    public Long getIdIzdavac() {
        return idIzdavac;
    }

    public void setIdIzdavac(Long idIzdavac) {
        this.idIzdavac = idIzdavac;
    }
    
}
