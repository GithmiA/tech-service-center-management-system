package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.CustomerDTO;
import model.dto.RepairDTO;
import model.entity.RepairsEntity;
import ropository.RepairManagementRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RepairManagementService {

    RepairManagementRepository repairManagementRepository = new RepairManagementRepository();

    public ObservableList<RepairDTO> loadTable() {

       List<Object[]> results = repairManagementRepository.getAllRepairs();

        ObservableList<RepairDTO> repairDTOList = FXCollections.observableArrayList();

        for (Object[] row : results) {

            RepairsEntity repairsEntity = (RepairsEntity) row[0];

            String customerName = (String) row[1];

            RepairDTO repairDTO = new RepairDTO();

            repairDTO.setRepairId(repairsEntity.getRepairId());
            repairDTO.setCustomerName(customerName);
            repairDTO.setDeviceType(repairsEntity.getDeviceType());
            repairDTO.setBrand(repairsEntity.getBrand());
            repairDTO.setModel(repairsEntity.getModel());
            repairDTO.setTechnician(repairsEntity.getTechnician());
            repairDTO.setReportedFault(repairsEntity.getReportedFault());
            repairDTO.setDiagnosis(repairsEntity.getDiagnosis());
            repairDTO.setEstimatedServiceCharge(repairsEntity.getEstimatedServiceCharge());
            repairDTO.setStatus(repairsEntity.getStatus());
            repairDTO.setTechnicianNotes(repairsEntity.getTechnicianNotes());
            repairDTO.setReceivedDate(repairsEntity.getReceivedDate());

            repairDTOList.add(repairDTO);

        }
        return repairDTOList;
    }

    public boolean updateRepairDevice(RepairDTO repairDTO) {

        return repairManagementRepository.updateDetails(repairDTO);
    }
}
