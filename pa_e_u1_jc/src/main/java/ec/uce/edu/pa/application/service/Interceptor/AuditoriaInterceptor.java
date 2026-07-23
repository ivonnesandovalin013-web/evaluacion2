package ec.uce.edu.pa.application.service.Interceptor;


import ec.uce.edu.pa.domain.model.AuditoriaVehiculo;
import ec.uce.edu.pa.domain.model.Vehiculo;
import io.quarkus.narayana.jta.QuarkusTransaction;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditable
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
public class AuditoriaInterceptor {

    @AroundInvoke
    public Object auditarOperacion(InvocationContext context) throws Exception {
      
        Object resultado = context.proceed();

        
        Auditable auditable = context.getMethod().getAnnotation(Auditable.class);
        String accion = auditable != null ? auditable.accion() : "";

        String placa = extraerPlaca(context, resultado);

        if (placa != null && !placa.isEmpty()) {
            final String placaFinal = placa;
            
            QuarkusTransaction.requiringNew().run(() -> {
                AuditoriaVehiculo audit = AuditoriaVehiculo.findById(placaFinal);
                if (audit == null) {
                    audit = new AuditoriaVehiculo();
                    audit.setPlaca(placaFinal);
                }

                switch (accion) {
                    case "INSERT":
                        audit.setInsertar(audit.getInsertar() + 1);
                        break;
                    case "UPDATE":
                        audit.setActualizar(audit.getActualizar() + 1);
                        break;
                    case "DELETE":
                        audit.setEliminar(audit.getEliminar() + 1);
                        break;
                    case "SELECT":
                        audit.setSeleccionar(audit.getSeleccionar() + 1);
                        break;
                }
                audit.persist();
            });
        }

        return resultado;
    }

    private String extraerPlaca(InvocationContext context, Object resultado) {
        Object[] parametros = context.getParameters();

      
        for (Object param : parametros) {
            if (param instanceof String && ((String) param).length() >= 6) {
                return (String) param;
            }
            if (param instanceof Vehiculo) {
                return ((Vehiculo) param).getPlaca();
            }
        }

        
        if (resultado instanceof Vehiculo) {
            return ((Vehiculo) resultado).getPlaca();
        }

        return null;
    }
}


