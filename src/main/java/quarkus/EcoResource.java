package quarkus;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;

import java.util.Optional;

@Path(("/saludar"))
public class EcoResource {

    @GET
    public String saludar(@QueryParam("mensaje") String mensaje) {

        return Optional.ofNullable(mensaje).map(m -> "> " + m).orElse("No hay mensaje a mostrar");

    }

    @GET
    @Path("/{nombre}")
    public String saludo(@PathParam("nombre") String nombre) {
        return "Hola " + nombre;
    }
    @GET
    @Path("/{nombre}/mayusculas")
    public String gritar(@PathParam("nombre") String nombre) {
        return "Hola " + nombre.toUpperCase();
    }

    /*
    @GET
    @Path(("/dias"))
    public String dias() {
        return "Hola mi rey, buenos días";
    }

    @GET
    @Path(("/tardes"))
    public String tardes() {
        return "Hola mi rey, buenas tardes";
    }

    @GET
    @Path(("/noches"))
    public String noches() {
        return "Hola mi rey, buenas noches";
    }
    */
}
