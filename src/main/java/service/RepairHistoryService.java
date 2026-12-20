package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.RepairAllocationDTO;
import model.entity.CustomerEntity;
import model.entity.RepairEntity;
import ropository.RepairHistoryRepository;

import java.math.BigDecimal;
import java.util.List;

public class RepairHistoryService {

    RepairHistoryRepository repository = new RepairHistoryRepository();

    public ObservableList<RepairAllocationDTO> loadTable() {


        ObservableList<RepairAllocationDTO> observableList = FXCollections.observableArrayList();
        List<Object[]> list = repository.getTableDetails();

        for (Object[] rows : list) {
            RepairAllocationDTO dto = new RepairAllocationDTO();

            CustomerEntity customerEntity = (CustomerEntity) rows[0];
            BigDecimal totalCost = (BigDecimal) rows[1];
            RepairEntity repairEntity = (RepairEntity) rows[2];

            dto.setRepairId(repairEntity.getRepairId());
            dto.setFullName(customerEntity.getFullName());
            dto.setDeviceType(repairEntity.getDeviceType());
            dto.setBrand(repairEntity.getBrand());
            dto.setReceivedDate(repairEntity.getReceivedDate());
            dto.setEstimatedCompletionDate(repairEntity.getEstimatedCompletionDate());
            dto.setStatus(repairEntity.getStatus());
            if (totalCost == null) {
                dto.setTotalCost(BigDecimal.ZERO);
            } else {
                dto.setTotalCost(totalCost);
            }
            dto.setCustomerId(customerEntity.getCustomerId());
            dto.setEmail(customerEntity.getEmail());
            dto.setPhoneNumber(customerEntity.getPhoneNumber());
            dto.setAddress(customerEntity.getAddress());
            dto.setModel(repairEntity.getModel());
            dto.setSerialNumber(repairEntity.getSerialNumber());
            dto.setTechnician(repairEntity.getTechnician());
            dto.setDiagnosis(repairEntity.getDiagnosis());
            dto.setFault(repairEntity.getReportedFault());
            dto.setTechnicianNotes(repairEntity.getTechnicianNotes());
            dto.setEstimatedServiceCharge(repairEntity.getEstimatedServiceCharge());

            observableList.add(dto);
        }
        return observableList;
    }
}
