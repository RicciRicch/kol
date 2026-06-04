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
@Table(name = "izdavac")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Izdavac.findAll", query = "SELECT i FROM Izdavac i"),
    @NamedQuery(name = "Izdavac.findById", query = "SELECT i FROM Izdavac i WHERE i.id = :id"),
    @NamedQuery(name = "Izdavac.findByNaziv", query = "SELECT i FROM Izdavac i WHERE i.naziv = :naziv"),
    @NamedQuery(name = "Izdavac.findByPib", query = "SELECT i FROM Izdavac i WHERE i.pib = :pib"),
    @NamedQuery(name = "Izdavac.findByMaticniBroj", query = "SELECT i FROM Izdavac i WHERE i.maticniBroj = :maticniBroj"),
    @NamedQuery(name = "Izdavac.findBySediste", query = "SELECT i FROM Izdavac i WHERE i.sediste = :sediste")})
public class Izdavac implements Serializable {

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
    @Column(name = "pib")
    private String pib;
    @Basic(optional = false)
    @Column(name = "maticni_broj")
    private String maticniBroj;
    @Basic(optional = false)
    @Column(name = "sediste")
    private String sediste;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "izdavac")
    private Collection<Knjiga> knjigaCollection;

    public Izdavac() {
    }

    public Izdavac(Long id) {
        this.id = id;
    }

    public Izdavac(Long id, String naziv, String pib, String maticniBroj, String sediste) {
        this.id = id;
        this.naziv = naziv;
        this.pib = pib;
        this.maticniBroj = maticniBroj;
        this.sediste = sediste;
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

    public String getPib() {
        return pib;
    }

    public void setPib(String pib) {
        this.pib = pib;
    }

    public String getMaticniBroj() {
        return maticniBroj;
    }

    public void setMaticniBroj(String maticniBroj) {
        this.maticniBroj = maticniBroj;
    }

    public String getSediste() {
        return sediste;
    }

    public void setSediste(String sediste) {
        this.sediste = sediste;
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
        if (!(object instanceof Izdavac)) {
            return false;
        }
        Izdavac other = (Izdavac) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "rs.ac.bg.fon.njtioc1.domain.Izdavac[ id=" + id + " ]";
    }
    
}
