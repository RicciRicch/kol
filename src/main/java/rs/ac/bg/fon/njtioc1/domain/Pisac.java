/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.njtioc1.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author ThinkPad
 */
@Entity
@Table(name = "pisac")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Pisac.findAll", query = "SELECT p FROM Pisac p"),
    @NamedQuery(name = "Pisac.findById", query = "SELECT p FROM Pisac p WHERE p.id = :id"),
    @NamedQuery(name = "Pisac.findByIme", query = "SELECT p FROM Pisac p WHERE p.ime = :ime"),
    @NamedQuery(name = "Pisac.findByPrezime", query = "SELECT p FROM Pisac p WHERE p.prezime = :prezime"),
    @NamedQuery(name = "Pisac.findByGodiste", query = "SELECT p FROM Pisac p WHERE p.godiste = :godiste"),
    @NamedQuery(name = "Pisac.findByEmail", query = "SELECT p FROM Pisac p WHERE p.email = :email"),
    @NamedQuery(name = "Pisac.findBySifra", query = "SELECT p FROM Pisac p WHERE p.sifra = :sifra")})
public class Pisac implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @Column(name = "ime")
    private String ime;
    @Basic(optional = false)
    @Column(name = "prezime")
    private String prezime;
    @Basic(optional = false)
    @Column(name = "godiste")
    private long godiste;
    @Basic(optional = false)
    @Column(name = "email")
    private String email;
    @Basic(optional = false)
    @Column(name = "sifra")
    private String sifra;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pisac")
    private Collection<Knjiga> knjigaCollection;

    public Pisac() {
    }

    public Pisac(Long id) {
        this.id = id;
    }

    public Pisac(Long id, String ime, String prezime, long godiste, String email, String sifra) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.godiste = godiste;
        this.email = email;
        this.sifra = sifra;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public long getGodiste() {
        return godiste;
    }

    public void setGodiste(long godiste) {
        this.godiste = godiste;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    @XmlTransient
    public Collection<Knjiga> getKnjigaCollection() {
        return knjigaCollection;
    }

    public void setKnjigaCollection(Collection<Knjiga> knjigaCollection) {
        this.knjigaCollection = knjigaCollection;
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
        if (!(object instanceof Pisac)) {
            return false;
        }
        Pisac other = (Pisac) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "rs.ac.bg.fon.njtioc1.domain.Pisac[ id=" + id + " ]";
    }
    
}
