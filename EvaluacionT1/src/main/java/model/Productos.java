package model;

import java.io.Serializable;

import jakarta.persistence.*;


@Entity
@Table(name = "productos")
public class Productos {
	
	@Id
    private Integer id_prod;

    @Column(nullable = false, length = 100)
    private String nom_prod;

    @ManyToOne
    @JoinColumn(name = "id_cate", nullable = false)
    private Categoria categoria;

    @Column(nullable = false)
    private Integer stock_actual;

    public Productos() {
    }

    // Getters y setters

    public Integer getId_prod() {
        return id_prod;
    }

    public void setId_prod(Integer id_prod) {
        this.id_prod = id_prod;
    }

    public String getNom_prod() {
        return nom_prod;
    }

    public void setNom_prod(String nom_prod) {
        this.nom_prod = nom_prod;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Integer getStock_actual() {
        return stock_actual;
    }

}
