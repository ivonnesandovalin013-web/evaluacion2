package ec.uce.edu.pa.application.service;

import ec.uce.edu.pa.domain.model.Vehiculo;
import ec.uce.edu.pa.infrastructure.repository.VehiculoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepositoryImpl vehiculoRepositoryImpl;


    public void guardar(Vehiculo vehiculo){
        this.vehiculoRepositoryImpl.persist(vehiculo);
    }

    public Vehiculo buscarPorPlaca(String placa){
        return this.vehiculoRepositoryImpl.buscarPorPlaca(placa);
    }

    public void eliminar(Integer id){
        this.vehiculoRepositoryImpl.deleteById(id);
    }

    public Vehiculo buscarPorId(Integer id){
        return this.vehiculoRepositoryImpl.findById(id);
    }

    public void actualizar(Vehiculo vehiculoActualizado, Integer id){
        Vehiculo vehiculoBase = this.buscarPorId(id);

        vehiculoBase.setPlaca(vehiculoActualizado.getPlaca());
        vehiculoBase.setMarca(vehiculoActualizado.getMarca());
        vehiculoBase.setModelo(vehiculoActualizado.getModelo());
    }

}
