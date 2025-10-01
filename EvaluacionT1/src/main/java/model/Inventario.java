package model;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.*;


@Entity
@Table(name = "inventario")
public class Inventario {
	

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer nro_inventario;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date fecha;

    @ManyToOne
    @JoinColumn(name = "id_prod", nullable = false)
    private Productos producto;

    @Column(nullable = false, precision = 10, scale = 2)
    private Double costo_ingreso;

    @Column(nullable = false, length = 255)
    private String motivo_ingreso;

    @Transient
    private int estado;

    public Inventario() {
        this.fecha = new Date(); // Por defecto la fecha actual
    }

    // Getters y setters

    public Integer getNro_inventario() {
        return nro_inventario;
    }

    public void setNro_inventario(Integer nro_inventario) {
        this.nro_inventario = nro_inventario;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Productos getProductos() {
        return producto;
    }

    public void setProductos(Productos producto) {
        this.producto = producto;
    }

    public Double getCosto_ingreso() {
        return costo_ingreso;
    }

    public void setCosto_ingreso(Double costo_ingreso) {
        this.costo_ingreso = costo_ingreso;
    }

    public String getMotivo_ingreso() {
        return motivo_ingreso;
    }

    public void setMotivo_ingreso(String motivo_ingreso) {
        this.motivo_ingreso = motivo_ingreso;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

}
