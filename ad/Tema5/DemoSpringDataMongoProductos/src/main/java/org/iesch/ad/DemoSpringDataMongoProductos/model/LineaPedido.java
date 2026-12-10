package org.iesch.ad.DemoSpringDataMongoProductos.model;

public class LineaPedido {
    private String skuProducto;
    private String nombreProducto;
    private Integer cantidad;
    private double precioUnitario;

    public Double getSubtotal (){
        return cantidad*precioUnitario;
    }

}
