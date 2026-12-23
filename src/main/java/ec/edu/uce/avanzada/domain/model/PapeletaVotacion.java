package ec.edu.uce.avanzada.domain.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Table(name= "papeletas")
@Entity
public class PapeletaVotacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="pape_id")
    private Integer id;
    @Column(name="pape_numero_certificado")
    private String numeroCertificado;
    @Column(name="pape_ provincia")
    private String provincia;
    @Column(name="pape_canton")
    private String canton;

    @OneToOne(cascade = {CascadeType.PERSIST,CascadeType.MERGE})
    @JoinColumn(name="pape_id_cedula")
    private Cedula cedula;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroCertificado() {
        return numeroCertificado;
    }

    public void setNumeroCertificado(String numeroCertificado) {
        this.numeroCertificado = numeroCertificado;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getCanton() {
        return canton;
    }

    public void setCanton(String canton) {
        this.canton = canton;
    }

    public Cedula getCedula() {
        return cedula;
    }

    public void setCedula(Cedula cedula) {
        this.cedula = cedula;
    }

    @Override
    public String toString() {
        return "PapeletaVotacion [id=" + id + ", numeroCertificado=" + numeroCertificado + ", provincia=" + provincia
                + ", canton=" + canton + ", cedula=" + cedula + "]";
    }
    
    

}
