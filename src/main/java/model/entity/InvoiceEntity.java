package model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "invoice")
public class InvoiceEntity {

    @Id
    @Column(name = "invoice_id")
    private String invoiceId;
    @Column(name = "repair_id",unique = true)
    private String repairId;
    @Column(name = "invoice_date")
    private LocalDate invoiceDate;
    @Column(name = "parts_total")
    private BigDecimal partsTotal;
    @Column(name = "service_change")
    private BigDecimal serviceChange;
    @Column(name = "grand_total")
    private BigDecimal grandTotal;
    @Column(name = "paid_amount")
    private BigDecimal paidAmount;
    @Column(name = "balance")
    private BigDecimal balance;
    @Column(name = "payment_status")
    private String paymentStatus;

    public InvoiceEntity() {
    }

    public InvoiceEntity(String invoiceId, String repairId, LocalDate invoiceDate, BigDecimal partsTotal, BigDecimal serviceChange, BigDecimal grandTotal, BigDecimal paidAmount, BigDecimal balance, String paymentStatus) {
        this.invoiceId = invoiceId;
        this.repairId = repairId;
        this.invoiceDate = invoiceDate;
        this.partsTotal = partsTotal;
        this.serviceChange = serviceChange;
        this.grandTotal = grandTotal;
        this.paidAmount = paidAmount;
        this.balance = balance;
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

    public BigDecimal getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(BigDecimal paidAmount) {
        this.paidAmount = paidAmount;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
