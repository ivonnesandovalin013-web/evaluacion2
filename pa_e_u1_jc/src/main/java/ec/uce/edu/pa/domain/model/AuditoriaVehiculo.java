package ec.uce.edu.pa.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditoria_vehiculo")
public class AuditoriaVehiculo extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "seq_auditoria_vehiculo_generator", sequenceName = "seq_auditoria_vehiculo", allocationSize = 1 )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "\"seq_auditoria_vehiculo_generator")
    @Column(name = "audi_placa")
    private String placa;

    @Column(name = "audi_insertar")
    private int insertar = 0;
    @Column(name = "audi_actulizar")
    private int actualizar = 0;
    @Column(name = "audi_eliminar")
    private int eliminar = 0;
    @Column(name = "audi_seleccionar")
    private int seleccionar = 0;

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public int getInsertar() {
        return insertar;
    }
    public void setInsertar(int insertar) {
        this.insertar = insertar;
    }
    public int getActualizar() {
        return actualizar;
    }
    public void setActualizar(int actualizar) {
        this.actualizar = actualizar;
    }
    public int getEliminar() {
        return eliminar;
    }
    public void setEliminar(int eliminar) {
        this.eliminar = eliminar;
    }
    public int getSeleccionar() {
        return seleccionar;
    }
    public void setSeleccionar(int seleccionar) {
        this.seleccionar = seleccionar;
    }
    
    
}
