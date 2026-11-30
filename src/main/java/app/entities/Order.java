
package app.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Order {

    private UUID orderId;
    private UUID customerId;
    private UUID salespersonId;

    private int width;
    private int length;
    private Integer shedWidth;
    private Integer shedLength;

    private String status;
    private BigDecimal salesPrice;
    private LocalDateTime creationDate;

    public Order(UUID orderId, UUID customerId,
                 UUID salespersonId, int width, int length,
                 Integer shedWidth, Integer shedLength,
                 String status, BigDecimal salesPrice,
                 LocalDateTime creationDate) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.salespersonId = salespersonId;
        this.width = width;
        this.length = length;
        this.shedWidth = shedWidth;
        this.shedLength = shedLength;
        this.status = status;
        this.salesPrice = salesPrice;
        this.creationDate = creationDate;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public UUID getSalespersonId() {
        return salespersonId;
    }

    public int getWidth() {
        return width;
    }

    public int getLength() {
        return length;
    }

    public Integer getShedWidth() {
        return shedWidth;
    }

    public Integer getShedLength() {
        return shedLength;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getSalesPrice() {
        return salesPrice;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setSalespersonId(UUID salespersonId) {
        this.salespersonId = salespersonId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setSalesPrice(BigDecimal salesPrice) {
        this.salesPrice = salesPrice;
    }
}

