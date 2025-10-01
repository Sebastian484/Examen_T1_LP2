package model;

import java.io.Serializable;

import jakarta.persistence.*;


@Entity
@Table(name = "categoria")
public class Categoria {
	
	@Id
    private Integer id_cate;

    @Column(nullable = false, length = 100)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FrecuenciaCompra frecuencia_compra;

    public Categoria() {
    }

    public Integer getId_cate() {
        return id_cate;
    }

    public void setId_cate(Integer id_cate) {
        this.id_cate = id_cate;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public FrecuenciaCompra getFrecuencia_compra() {
        return frecuencia_compra;
    }

    public void setFrecuencia_compra(FrecuenciaCompra frecuencia_compra) {
        this.frecuencia_compra = frecuencia_compra;
    }
	 		
}
