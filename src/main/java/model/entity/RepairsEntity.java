package model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "repairs")
public class RepairsEntity {

    @Id
    @Column(name = "repair_id")
    private String repairId;
    @Column(name = "customer_id")
    private String customerId;
    @Column(name = "device_type")
    private String deviceType;
    @Column(name = "brand")
    private String brand;
    @Column(name = "model")
    private String model;
    @Column(name = "serial_number")
    private String serialNumber;
    @Column(name = "reported_fault")
    private String reportedFault;
    @Column(name = "received_date")
    private LocalDate receivedDate;
    @Column(name = "estimated_completion_date")
    private LocalDate estimatedCompletionDate;
    @Column(name = "technician")
    private String technician;
    @Column(name = "estimatedservicecharge")
    private BigDecimal estimatedServiceCharge;
    @Column(name = "status")
    private String status;
    @Column(name = "diagnosis")
    private String diagnosis;
    @Column(name = "technician_notes")
    private String technicianNotes;


    public RepairsEntity() {
    }

    public RepairsEntity(String repairId, String customerId, String deviceType, String brand, String model, String serialNumber, String reportedFault, LocalDate receivedDate, LocalDate estimatedCompletionDate, String technician, BigDecimal estimatedServiceCharge, String status) {
        this.repairId = repairId;
        this.customerId = customerId;
        this.deviceType = deviceType;
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.reportedFault = reportedFault;
        this.receivedDate = receivedDate;
        this.estimatedCompletionDate = estimatedCompletionDate;
        this.technician = technician;
        this.estimatedServiceCharge = estimatedServiceCharge;
        this.status = status;
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getReportedFault() {
        return reportedFault;
    }

    public void setReportedFault(String reportedFault) {
        this.reportedFault = reportedFault;
    }

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public void setReceivedDate(LocalDate receivedDate) {
        this.receivedDate = receivedDate;
    }

    public LocalDate getEstimatedCompletionDate() {
        return estimatedCompletionDate;
    }

    public void setEstimatedCompletionDate(LocalDate estimatedCompletionDate) {
        this.estimatedCompletionDate = estimatedCompletionDate;
    }

    public String getTechnician() {
        return technician;
    }

    public void setTechnician(String technician) {
        this.technician = technician;
    }

    public BigDecimal getEstimatedServiceCharge() {
        return estimatedServiceCharge;
    }

    public void setEstimatedServiceCharge(BigDecimal estimatedServiceCharge) {
        this.estimatedServiceCharge = estimatedServiceCharge;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getTechnicianNotes() {
        return technicianNotes;
    }

    public void setTechnicianNotes(String technicianNotes) {
        this.technicianNotes = technicianNotes;
    }
}
