package model.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "Spareparts")
public class SparePartsEntity {

    @Id
    @Column(name = "partId")
    private String partId;
    @Column(name = "partName")
    private String partName;
    @Column(name = "category")
    private String category;
    @Column(name = "compatibleDevice")
    private String compatibleDevice;
    @Column(name = "unitPrice")
    private BigDecimal unitPrice;
    @Column(name = "stockQuantity")
    private Integer stockQuantity;
    @Column(name = "reorderLevel")
    private Integer reorderLevel;

    public SparePartsEntity() {
    }

    public SparePartsEntity(String partId, String partName, String category, String compatibleDevice, BigDecimal unitPrice, Integer stockQuantity, Integer reorderLevel) {
        this.partId = partId;
        this.partName = partName;
        this.category = category;
        this.compatibleDevice = compatibleDevice;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.reorderLevel = reorderLevel;
    }

    public String getPartId() {
        return partId;
    }

    public void setPartId(String partId) {
        this.partId = partId;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCompatibleDevice() {
        return compatibleDevice;
    }

    public void setCompatibleDevice(String compatibleDevice) {
        this.compatibleDevice = compatibleDevice;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Integer getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(Integer reorderLevel) {
        this.reorderLevel = reorderLevel;
    }
}
