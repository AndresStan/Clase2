package org.iesch.ad.DemoSpringDataMongoProductos.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Direccion {

    private String calle;
    private String ciudad;
    private String codigoPostal;


}
