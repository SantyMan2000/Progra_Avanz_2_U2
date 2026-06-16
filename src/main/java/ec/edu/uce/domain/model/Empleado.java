package ec.edu.uce.domain.model;

import java.io.Serial;
import java.time.LocalDateTime;

import org.hibernate.annotations.Cache;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name = "empleado")
@Entity
public class Empleado {
@Id
@SequenceGenerator(name = "seq_empleado_generador", sequenceName = "seq_empleado", allocationSize = 1)
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_empleado_generador")

    @Column(name = "id")
    private Integer id;
    @Column(name = "nombre")
    private Double salario;
    @Column(name = "fecha_ingreso")
    private LocalDateTime fechaIngreso;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "emp_ciudadano")
    private Ciudadano ciudadano;

    //SET Y GET


    public Ciudadano getCiudadano() {
        return ciudadano;
    }
    public void setCiudadano(Ciudadano ciudadano) {
        this.ciudadano = ciudadano;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Double getSalario() {
        return salario;
    }
    public void setSalario(Double salario) {
        this.salario = salario;
    }
    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }
    public void setFechaIngreso(LocalDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    @Override
    public String toString() {
        return "Empleado [id=" + id + ", salario=" + salario + ", fechaIngreso=" + fechaIngreso + "]";
    }
}
