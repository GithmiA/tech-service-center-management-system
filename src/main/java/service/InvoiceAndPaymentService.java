package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.InvoicePaymentDTO;
import model.dto.RepairAllocationDTO;
import model.dto.RepairPartsDTO;
import model.entity.CustomerEntity;
import model.entity.RepairEntity;
import model.entity.RepairPartsEntity;
import ropository.InvoiceAndPaymentRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class InvoiceAndPaymentService {

    InvoiceAndPaymentRepository repository = new InvoiceAndPaymentRepository();

    public ObservableList<RepairAllocationDTO> getAllReadyRepair() {

        ObservableList<RepairAllocationDTO> resultList = FXCollections.observableArrayList();

        try {
            List<Object[]> list = repository.getAllReadyRepairs();

            for (Object[] row : list) {
                CustomerEntity customerEntity = (CustomerEntity) row[0];
                RepairEntity repairEntity = (RepairEntity) row[1];

                RepairAllocationDTO dto = new RepairAllocationDTO();

                dto.setRepairId(repairEntity.getRepairId());
                dto.setFullName(customerEntity.getFullName());
                dto.setDeviceType(repairEntity.getDeviceType());
                dto.setBrand(repairEntity.getBrand());
                dto.setTechnician(repairEntity.getTechnician());
                dto.setReceivedDate(repairEntity.getReceivedDate());
                dto.setStatus(repairEntity.getStatus());
                dto.setCustomerId(customerEntity.getCustomerId());
                dto.setPhoneNumber(customerEntity.getPhoneNumber());
                dto.setEmail(customerEntity.getEmail());
                dto.setAddress(customerEntity.getAddress());
                dto.setModel(repairEntity.getModel());
                dto.setSerialNumber(repairEntity.getSerialNumber());
                dto.setEstimatedServiceCharge(repairEntity.getEstimatedServiceCharge());


                resultList.add(dto);
            }
            return resultList;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ObservableList<RepairPartsDTO> loadSparePartsTable(String repairId) {

        ObservableList<RepairPartsDTO> partsDTOS = FXCollections.observableArrayList();

        try {
            List<Object[]> resultList = repository.getAllSpareParts(repairId);

            for (Object[] row : resultList) {

                RepairPartsEntity repairPartsEntity = (RepairPartsEntity) row[0];
                String partName = (String) row[1];

                RepairPartsDTO partsDTO = new RepairPartsDTO();

                partsDTO.setPartId(repairPartsEntity.getPartId());
                partsDTO.setPartName(partName);
                partsDTO.setQuantity(repairPartsEntity.getQuantity());
                partsDTO.setUnitPrice(repairPartsEntity.getUnitPrice());
                partsDTO.setLineTotal(repairPartsEntity.getLineTotal());

                partsDTOS.add(partsDTO);
            }
            return partsDTOS;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public BigDecimal getTotalLineCost(String repairId) {

       BigDecimal totalCost = repository.getTotalLineCost(repairId);
       return totalCost;
    }

    public BigDecimal calculateBalance(BigDecimal amount, BigDecimal total) {

        if (amount.compareTo(total) >= 0) {
            return BigDecimal.ZERO;
        }

        return total.subtract(amount);
    }

    public String genarateInviceId() {

        String maxId = repository.getLastInvoiceId();
        int nextId = 1;
        if (maxId != null) {
            nextId = Integer.parseInt(maxId.substring(4)) + 1;
        }
        String newInvoiceId = String.format("INV-%03d", nextId);
        return newInvoiceId;

    }

    public BigDecimal getChange(String newValue, String grandTotal) {

        BigDecimal amountPaid = new BigDecimal(newValue);
        BigDecimal total = new BigDecimal(grandTotal);

        if (amountPaid.compareTo(total) >= 0) {
           return amountPaid.subtract(total);
        } else {
            return BigDecimal.ZERO;
        }
    }

    public String genaratePaymentId() {

        String maxId = repository.generate();
        int nextId = 1;
        if (maxId != null) {
            nextId = Integer.parseInt(maxId.substring(4)) + 1;
        }
        String newPaymentId = String.format("PAY-%03d", nextId);

        return newPaymentId;
    }

    public boolean confirmPayment(InvoicePaymentDTO dto) {

        return repository.saveInvoiceAndPayment(dto);
    }

    public void updateRepairStatus(String repairId) {

        repository.UpdateRepairStatus(repairId);
    }

    public InvoicePaymentDTO hasRecord(String repairId) {
       Object[] results =  repository.getInvoiceDetails(repairId);
        InvoicePaymentDTO dto = new InvoicePaymentDTO();

       try {
           if (results != null) {

               String invoiceId = (String) results[0];
               LocalDate invoiceDate = (LocalDate) results[1];
               BigDecimal balance = (BigDecimal) results[2];

               dto.setInvoiceId(invoiceId);
               dto.setInvoiceDate(invoiceDate);
               dto.setBalance(balance);

               return dto;
           }
           return null;
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }

    public Boolean UpdateInvoice(InvoicePaymentDTO dto) {

        return repository.updateInvoice(dto);
    }

    public Boolean savePayment(InvoicePaymentDTO dto) {
        return repository.savePayment(dto);
    }
}
