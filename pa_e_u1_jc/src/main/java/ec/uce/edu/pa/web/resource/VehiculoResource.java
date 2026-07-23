package ec.uce.edu.pa.web.resource;

import ec.uce.edu.pa.application.service.VehiculoService;
import ec.uce.edu.pa.domain.model.Vehiculo;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/vehiculo")
public class VehiculoResource {

    @Inject
    private VehiculoService vehiculoService;

    //http://localhost:8080/vehiculo/buscarPorPlaca/
    @Path("/buscarPorPlaca/{placa}")
    @GET
   public Vehiculo buscarPorPlaca(@PathParam("placa")String placa){
    return this.vehiculoService.buscarPorPlaca(placa);
   }

   //http://localhost:8080/vehiculo/guardar
   @Path("/guardar")
   @POST
    public void guardar(Vehiculo vehiculo){
        this.vehiculoService.guardar(vehiculo);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Vehiculo vehiculoActualizado, @PathParam("id")Integer id){
        this.vehiculoService.actualizar(vehiculoActualizado, id);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id")Integer id){
        this.vehiculoService.eliminar(id);
    }

}
