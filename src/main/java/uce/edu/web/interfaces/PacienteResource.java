package uce.edu.web.interfaces;

import java.util.List;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import uce.edu.web.application.PacienteService;
import uce.edu.web.application.representation.PacienteRepresentation;
import uce.edu.web.domain.Paciente;

@Path("/pacientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PacienteResource {

    @Inject
    PacienteService pacienteService;

    @Context
    UriInfo uriInfo;

    @GET
    @RolesAllowed("admin")
    public List<PacienteRepresentation> listarTodos() {
        List<Paciente> pacientes = pacienteService.listarEntidades();
        List<PacienteRepresentation> reps = pacienteService.mapperLista(pacientes);

        for (PacienteRepresentation pr : reps) {
            pr.link = uriInfo.getBaseUriBuilder()
                    .path(PacienteResource.class)
                    .path(String.valueOf(pr.id))
                    .build()
                    .toString();
        }
        return reps;
    }

    @GET
    @Path("/{id}")
    @RolesAllowed("admin")
    public Response buscarPorId(@PathParam("id") Integer id) {
        Paciente p = pacienteService.buscarPorId(id);
        if (p == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        PacienteRepresentation pr = pacienteService.mapper(p);
        return Response.ok(pr).build();
    }
}