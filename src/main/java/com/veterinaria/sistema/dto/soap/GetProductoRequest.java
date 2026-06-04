package com.veterinaria.sistema.dto.soap;
import jakarta.xml.bind.anottation.*;

@xmlRootElement(namespace = "http://com.veterinaria.sistema/soap", name = "GetProductoRequest")
@xmlaccessorType(XmlAccessType.Field)

public class GetProductoRequest {

    @XmlElement(namespace = "http://com.veterinaria.sistema/soap")

    private Long id;

    public Long getId() { return id; }

    public void setId(Long id) {this.id = id; }

}
