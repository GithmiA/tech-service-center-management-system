package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.CustomerDTO;
import model.dto.RepairAllocationDTO;
import model.dto.RepairDTO;
import model.entity.CustomerEntity;
import model.entity.RepairEntity;
import ropository.RepairPartsAllocationRepository;

import java.util.List;

public class RepairPartsAllocationService {

    RepairPartsAllocationRepository repository = new RepairPartsAllocationRepository();

    public ObservableList<RepairAllocationDTO> loadTable() {

        List<Object[]> resultList = repository.getRepairDetails();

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

            repairDTOS.add(repairAllocationDTO);

        }
        return repairDTOS;
    }
}
