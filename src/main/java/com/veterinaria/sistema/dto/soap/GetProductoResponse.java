package com.veterinaria.sistema.dto.soap;
import jakarta.xml.bind.anottation.*;

@XmlRootElement(namespace = "http://com.veterinaria.sistema/soap", name = "getProductoResponse")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetProductoResponse {

    @XmlElement(namespace = "http://com.veterinaria.sistema/soap")
    private Long id;

    @XmlElement(namespace = "http://com.veterinaria.sistema/soap")
    private String nombre;

    @XmlElement(namespace = "http://com.veterinaria.sistema/soap")
    private Double precio;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
}