package uce.edu.web.infraestructure;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.web.domain.Paciente;


@ApplicationScoped
public class PacienteRepository implements PanacheRepositoryBase<Paciente, Integer> {
}