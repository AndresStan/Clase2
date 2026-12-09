package org.iesch.ad.DemoSpringDataMongoProductos.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collation = "pedidos")
public class Pedido {

    @Id
    private String id;
    private String codigoPedido;
    private String clienteEmail;
    private LocalDateTime fecha;
    private String estado; // PENDIENTE, ENVIADO, ENTREGADO
    // Subdocumento embebido 1:1 MONGO
    private Direccion direccionEnvio;


    // Lista de subdocumentos embebidos (1:N)
    @Builder.Default
    private List<LineaPedido> lineaPedidos;





}
