package model.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class InvoiceEntity {

    private String invoiceId;
    private String repairId;
    private LocalDate invoiceDate;
    private BigDecimal partsTotal;
    private BigDecimal serviceChange;
    private BigDecimal grandTotal;
    private String paymentStatus;

    public InvoiceEntity() {
    }

    public InvoiceEntity(String invoiceId, String repairId, LocalDate invoiceDate, BigDecimal partsTotal, BigDecimal serviceChange, BigDecimal grandTotal, String paymentStatus) {
        this.invoiceId = invoiceId;
        this.repairId = repairId;
        this.invoiceDate = invoiceDate;
        this.partsTotal = partsTotal;
        this.serviceChange = serviceChange;
        this.grandTotal = grandTotal;
        this.paymentStatus = paymentStatus;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public BigDecimal getPartsTotal() {
        return partsTotal;
    }

    public void setPartsTotal(BigDecimal partsTotal) {
        this.partsTotal = partsTotal;
    }

    public BigDecimal getServiceChange() {
        return serviceChange;
    }

    public void setServiceChange(BigDecimal serviceChange) {
        this.serviceChange = serviceChange;
    }

    public BigDecimal getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(BigDecimal grandTotal) {
        this.grandTotal = grandTotal;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
