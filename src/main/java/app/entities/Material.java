
package app.entities;

import java.math.BigDecimal;
import java.util.UUID;

public class Material {

    private UUID materialId;
    private String name;
    private String unit;
    private int length;
    private BigDecimal price;
    private String type;

    public Material(UUID materialId, String name,
                    String type, String unit, int length,
                    BigDecimal price) {
        this.materialId = materialId;
        this.name = name;
        this.type = type;
        this.unit = unit;
        this.length = length;
        this.price = price;
    }

    public Material(Object materialId, String name, String type, String unit, int length, double price) {
    }

    public UUID getMaterialId() {
        return materialId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public int getLength() {
        return length;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}

