
package app.entities;

import java.util.UUID;

public class OrderLine {

    private UUID orderLineId;
    private UUID orderId;
    private UUID materialId;
    private int quantity;
    private String description;

    public OrderLine(UUID orderLineId, UUID orderId,
                     UUID materialId, int quantity,
                     String description) {
        this.orderLineId = orderLineId;
        this.orderId = orderId;
        this.materialId = materialId;
        this.quantity = quantity;
        this.description = description;
    }
    public OrderLine(UUID materialId, int quantity, String description) {
        this.materialId = materialId;
        this.quantity = quantity;
        this.description = description;
    }

    public UUID getOrderLineId() {
        return orderLineId;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public UUID getMaterialId() {
        return materialId;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

