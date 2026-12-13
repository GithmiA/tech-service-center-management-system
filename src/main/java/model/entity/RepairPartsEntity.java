package model.entity;

import java.math.BigDecimal;

public class RepairPartsEntity {

    private Integer repairPartsId;
    private String repairId;
    private String partId;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal lineTotal;

    public RepairPartsEntity() {
    }

    public RepairPartsEntity(Integer repairPartsId, String repairId, String partId, Integer quantity, BigDecimal unitPrice, BigDecimal lineTotal) {
        this.repairPartsId = repairPartsId;
        this.repairId = repairId;
        this.partId = partId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.lineTotal = lineTotal;
    }

    public Integer getRepairPartsId() {
        return repairPartsId;
    }

    public void setRepairPartsId(Integer repairPartsId) {
        this.repairPartsId = repairPartsId;
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }

    public String getPartId() {
        return partId;
    }

    public void setPartId(String partId) {
        this.partId = partId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(BigDecimal lineTotal) {
        this.lineTotal = lineTotal;
    }
}
