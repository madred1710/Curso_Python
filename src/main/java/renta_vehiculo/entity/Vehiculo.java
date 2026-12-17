
package renta_vehiculo.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "vehiculo")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "marca", nullable = false,
            length = 50)
    private String marca;

    @Column(name = "modelo", nullable = false,
            length = 50)
    private String modelo;

    @Column(name = "categoria", nullable = false,
            length = 30)
    private String categoria;

    @Column(name = "tarifa", nullable = false,
            precision = 10, scale = 2)
    private BigDecimal tarifa;

    @Column(name = "estado", nullable = false,
            length = 20)
    private String estado = "Disponible";

    // Constructor 
    public Vehiculo() {
    }

    // Getters y Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getTarifa() {
        return tarifa;
    }

    public void setTarifa(BigDecimal tarifa) {
        this.tarifa = tarifa;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
