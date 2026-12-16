package model.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "repair_parts")
public class RepairPartsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "repair_parts_id")
    private Integer repairPartsId;
    @Column(name = "repair_id")
    private String repairId;
    @Column(name = "part_id")
    private String partId;
    @Column(name = "quantity")
    private Integer quantity;
    @Column(name = "unit_price")
    private BigDecimal unitPrice;
    @Column(name = "line_total")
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
