package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.RepairAllocationDTO;
import model.dto.RepairPartsDTO;
import model.entity.CustomerEntity;
import model.entity.RepairEntity;
import model.entity.RepairPartsEntity;
import ropository.InvoiceAndPaymentRepository;

import java.math.BigDecimal;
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

    public BigDecimal calculateBalance(String newValue, String grandTotal) {

        BigDecimal amount = new BigDecimal(newValue);
        BigDecimal total = new BigDecimal(grandTotal);

             return amount.subtract(total);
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
}
