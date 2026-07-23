package ec.uce.edu.pa.web.resource;

import ec.uce.edu.pa.application.service.CiudadanoService;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@Path("/ciudadano")
public class CiudadanoResource {

    @Inject
    private CiudadanoService ciudadanoService;

    @POST
    @Path("/cargar")
    public Uni<String> cargarCiudadanos(@QueryParam("ruta") String rutaArchivo) {
        return ciudadanoService.procesarArchivoParalelo(rutaArchivo);
    }
}

