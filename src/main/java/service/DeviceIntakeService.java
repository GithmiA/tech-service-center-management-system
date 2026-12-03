package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.CustomerDTO;
import model.dto.RepairDTO;
import model.entity.CustomerEntity;
import ropository.RepairRepository;

import java.util.ArrayList;
import java.util.List;

public class DeviceIntakeService {

    RepairRepository repairRepository = new RepairRepository();

    public String generateRepairId(boolean b) {

        if (b) {
            String maxId = repairRepository.getLastRepairId();
            int nextId = 1;
            if (maxId != null) {
                nextId = Integer.parseInt(maxId.substring(1)) + 1;
            }
            String newCustomerId = String.format("R%03d", nextId);
            return newCustomerId;
        }
        return "false";
    }

    public List<CustomerDTO> getAllCustomers() {

        List<CustomerDTO> customerDTOList = new ArrayList<>();

        try {
            List<CustomerEntity> customerEntityList = repairRepository.getAllCustomer();

            for (CustomerEntity customerEntity : customerEntityList) {
                CustomerDTO customerDTO = new CustomerDTO();

                customerDTO.setCustomerId(customerEntity.getCustomerId());
                customerDTO.setFullName(customerEntity.getFullName());

                customerDTOList.add(customerDTO);
            }
            return customerDTOList;

        } catch (Exception e) {
            throw new RuntimeException("Device Added Failed!",e);
        }

    }

    public void registerDivice(RepairDTO repairDTO) {

        repairRepository.saveDevice(repairDTO);
    }
}
