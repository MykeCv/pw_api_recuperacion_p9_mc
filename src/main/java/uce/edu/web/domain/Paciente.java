package uce.edu.web.domain;
import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "paciente")
public class Paciente extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @Column(length = 80, nullable = false)
    public String nombre;

    @Column(length = 80, nullable = false)
    public String apellido;

    @Column(length = 120)
    public String direccion;

    public LocalDate fechaNacimiento;
}