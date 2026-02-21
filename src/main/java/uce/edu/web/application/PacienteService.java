package uce.edu.web.application;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.web.application.representation.PacienteRepresentation;
import uce.edu.web.domain.Paciente;
import uce.edu.web.infraestructure.PacienteRepository;

@ApplicationScoped
public class PacienteService {

    @Inject
    PacienteRepository pacienteRepository;

    public List<Paciente> listarEntidades() {
        return pacienteRepository.listAll();
    }

    public Paciente buscarPorId(Integer id) {
        return pacienteRepository.findById(id);
    }

    public PacienteRepresentation mapper(Paciente p) {
        if (p == null) return null;
        PacienteRepresentation pr = new PacienteRepresentation();
        pr.id = p.id;
        pr.nombre = p.nombre;
        pr.apellido = p.apellido;
        pr.direccion = p.direccion;
        pr.fechaNacimiento = p.fechaNacimiento;
        return pr;
    }

    public List<PacienteRepresentation> mapperLista(List<Paciente> pacientes) {
        List<PacienteRepresentation> out = new ArrayList<>();
        for (Paciente p : pacientes) out.add(mapper(p));
        return out;
    }
}