/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author ThinkPad
 */
@Entity
@Table(name = "knjiga")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Knjiga.findAll", query = "SELECT k FROM Knjiga k"),
    @NamedQuery(name = "Knjiga.findById", query = "SELECT k FROM Knjiga k WHERE k.id = :id"),
    @NamedQuery(name = "Knjiga.findByNaziv", query = "SELECT k FROM Knjiga k WHERE k.naziv = :naziv"),
    @NamedQuery(name = "Knjiga.findByDatumIzdavanja", query = "SELECT k FROM Knjiga k WHERE k.datumIzdavanja = :datumIzdavanja"),
    @NamedQuery(name = "Knjiga.findByTiraz", query = "SELECT k FROM Knjiga k WHERE k.tiraz = :tiraz")})
public class Knjiga implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @Column(name = "naziv")
    private String naziv;
    @Basic(optional = false)
    @Column(name = "datum_izdavanja")
    @Temporal(TemporalType.DATE)
    private Date datumIzdavanja;
    @Basic(optional = false)
    @Column(name = "tiraz")
    private long tiraz;
    @JoinColumn(name = "pisac", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Pisac pisac;
    @JoinColumn(name = "izdavac", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Izdavac izdavac;

    public Knjiga() {
    }

    public Knjiga(Long id) {
        this.id = id;
    }

    public Knjiga(Long id, String naziv, Date datumIzdavanja, long tiraz) {
        this.id = id;
        this.naziv = naziv;
        this.datumIzdavanja = datumIzdavanja;
        this.tiraz = tiraz;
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

    public Date getDatumIzdavanja() {
        return datumIzdavanja;
    }

    public void setDatumIzdavanja(Date datumIzdavanja) {
        this.datumIzdavanja = datumIzdavanja;
    }

    public long getTiraz() {
        return tiraz;
    }

    public void setTiraz(long tiraz) {
        this.tiraz = tiraz;
    }

    public Pisac getPisac() {
        return pisac;
    }

    public void setPisac(Pisac pisac) {
        this.pisac = pisac;
    }

    public Izdavac getIzdavac() {
        return izdavac;
    }

    public void setIzdavac(Izdavac izdavac) {
        this.izdavac = izdavac;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Knjiga)) {
            return false;
        }
        Knjiga other = (Knjiga) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "rs.ac.bg.fon.njtioc1.domain.Knjiga[ id=" + id + " ]";
    }
    
}
