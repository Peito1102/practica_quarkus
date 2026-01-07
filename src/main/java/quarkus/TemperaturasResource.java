package quarkus;

import entities.Temperatura;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import services.TemperaturaService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;

@Path("/temperaturas")
public class TemperaturasResource {

    @Inject
    private TemperaturaService temperaturas;

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/create")
    public Temperatura nueva(Temperatura temperatura) {
        temperaturas.addTemperatura(temperatura);
        return temperatura;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/uno")
    public Temperatura medicion() {
        return new Temperatura("Medellín", 20, 24);
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/list")
    public List<Temperatura> list() {
        return temperaturas.obtenerTemperaturas();
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Path("/maxima")
    public Response maxima() {
        OptionalInt max = temperaturas.maxima();

        if (max.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("No se puede hallar el maximo porque no hay temperaturas.").build();
        }

        return Response.ok(max.getAsInt()).build();
    }

}
