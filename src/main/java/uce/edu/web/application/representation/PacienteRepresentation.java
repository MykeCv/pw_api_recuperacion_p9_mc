package uce.edu.web.application.representation;

import java.time.LocalDate;

public class PacienteRepresentation {
    public Integer id;
    public String nombre;
    public String apellido;
    public String direccion;
    public LocalDate fechaNacimiento;

    // HATEOAS
    public String link;
}