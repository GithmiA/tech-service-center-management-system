package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.CustomerDTO;
import model.dto.RepairAllocationDTO;
import model.dto.RepairDTO;
import model.dto.RepairPartsDTO;
import model.entity.CustomerEntity;
import model.entity.RepairEntity;
import model.entity.RepairPartsEntity;
import ropository.RepairPartsAllocationRepository;
import java.math.BigDecimal;
import java.util.List;

public class RepairPartsAllocationService {

    RepairPartsAllocationRepository repository = new RepairPartsAllocationRepository();

    public ObservableList<RepairAllocationDTO> loadTable() {

        List<Object[]> resultList = repository.getRepairDetails();
        List<Object[]> results = repository.getRepairPartsDetails();

        ObservableList<RepairAllocationDTO> repairDTOS = FXCollections.observableArrayList();

        for(Object[] row : resultList) {

            CustomerEntity customerEntity = (CustomerEntity) row[0];
            RepairEntity repairsEntity = (RepairEntity) row[1];

            RepairAllocationDTO repairAllocationDTO = new RepairAllocationDTO();

            repairAllocationDTO.setRepairId(repairsEntity.getRepairId());
            repairAllocationDTO.setFullName(customerEntity.getFullName());
            repairAllocationDTO.setDeviceType(repairsEntity.getDeviceType());
            repairAllocationDTO.setCustomerId(customerEntity.getCustomerId());
            repairAllocationDTO.setEmail(customerEntity.getEmail());
            repairAllocationDTO.setAddress(customerEntity.getAddress());
            repairAllocationDTO.setPhoneNumber(customerEntity.getPhoneNumber());
            repairAllocationDTO.setBrand(repairsEntity.getBrand());
            repairAllocationDTO.setModel(repairsEntity.getModel());
            repairAllocationDTO.setSerialNumber(repairsEntity.getSerialNumber());
            repairAllocationDTO.setReceivedDate(repairsEntity.getReceivedDate());
            repairAllocationDTO.setTechnician(repairsEntity.getTechnician());
            repairAllocationDTO.setEstimatedServiceCharge(repairsEntity.getEstimatedServiceCharge());
            repairAllocationDTO.setStatus(repairsEntity.getStatus());
            repairAllocationDTO.setDiagnosis(repairsEntity.getDiagnosis());
            repairAllocationDTO.setPartsCount(0L);
            repairAllocationDTO.setTotalCost(BigDecimal.ZERO);

            for (Object[] rows : results) {

                String repairId = (String) rows[0];

                if (repairId.equals(repairsEntity.getRepairId())) {

                    BigDecimal totalCost = (BigDecimal) rows[1];
                    Long totalParts = (long) rows[2];

                    repairAllocationDTO.setPartsCount(totalParts);
                    repairAllocationDTO.setTotalCost(totalCost);

                    break;
                }

            }

            repairDTOS.add(repairAllocationDTO);

        }
        return repairDTOS;
    }

    public ObservableList<RepairPartsDTO> getAllRepairParts(String repairId) {

        ObservableList<RepairPartsDTO> partsDTOS = FXCollections.observableArrayList();

        try {
            List<Object[]> resultList = repository.getAllRepairParts(repairId);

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
}
