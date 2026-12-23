package ec.edu.uce.avanzada.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name= "cedulas")
@Entity
public class Cedula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="cedu_id")
    private Integer id;
     @Column(name="cedu_numero_cedula")
    private String numeroCedula;
     @Column(name="cedu_nombre")
    private String nombre;
     @Column(name="cedu_apellido")
    private String apellido;
    
     public Integer getId() {
         return id;
     }
     public void setId(Integer id) {
         this.id = id;
     }
     public String getNumeroCedula() {
         return numeroCedula;
     }
     public void setNumeroCedula(String numeroCedula) {
         this.numeroCedula = numeroCedula;
     }
     public String getNombre() {
         return nombre;
     }
     public void setNombre(String nombre) {
         this.nombre = nombre;
     }
     public String getApellido() {
         return apellido;
     }
     public void setApellido(String apellido) {
         this.apellido = apellido;
     }
     
     @Override
     public String toString() {
        return "Cedula [id=" + id + ", numeroCedula=" + numeroCedula + ", nombre=" + nombre + ", apellido=" + apellido
                + "]";
     }

    

}
