package ec.uce.edu.pa.application.service;

import java.nio.file.Paths;

import ec.uce.edu.pa.infrastructure.repository.CiudadanoRepositoryImpl;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CiudadanoService {

    @Inject
    private CiudadanoRepositoryImpl ciudadanoRepositoryImpl;

    public Uni<String> procesarArchivoParalelo(String rutaArchivo) {
        return Uni.createFrom().item(() -> {
            try {
                Path path = Paths.get("C:\Users\fing.labcom\Downloads\ciudadanos_100_mil.txt");
                return Files.readAllLines(path);
            } catch (Exception e) {
                throw new RuntimeException("Error al leer el archivo: " + e.getMessage());
            }
        })
        .runSubscriptionOn(Infrastructure.getDefaultWorkerPool()) 
        .onItem().transformToMulti(lineas -> Multi.createFrom().iterable(lineas))
       
        .emitOn(Infrastructure.getDefaultWorkerPool())
        .onItem().transformToUniAndMerge(linea -> Uni.createFrom().item(() -> {
            String[] datos = linea.split(",");
            if (datos.length >= 4) {
                Ciudadano c = new Ciudadano();
                c.setCedula(datos[0].trim());
                c.setNombre(datos[1].trim());
                c.setApellido(datos[2].trim());
                c.setGenero(datos[3].trim());

                
                QuarkusTransaction.requiringNew().run(() -> {
                    ciudadanoRepository.persist(c);
                });
            }
            return "OK";
        }))
        .collect().asList()
        .onItem().transform(resultados -> "Procesamiento masivo completado. Registros insertados: " + resultados.size());
    }
}
