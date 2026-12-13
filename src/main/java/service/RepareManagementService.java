package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.RepareDTO;
import model.entity.ReparesEntity;
import ropository.RepareManagementRepository;

import java.util.List;

public class RepareManagementService {

    RepareManagementRepository repairManagementRepository = new RepareManagementRepository();

    public ObservableList<RepareDTO> loadTable() {

       List<Object[]> results = repairManagementRepository.getAllRepairs();

        ObservableList<RepareDTO> repairDTOList = FXCollections.observableArrayList();

        for (Object[] row : results) {

            ReparesEntity repairsEntity = (ReparesEntity) row[0];

            String customerName = (String) row[1];

            RepareDTO repairDTO = new RepareDTO();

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

    public boolean updateRepairDevice(RepareDTO repairDTO) {

        return repairManagementRepository.updateDetails(repairDTO);
    }
}
