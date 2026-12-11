package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.CustomerDTO;
import model.dto.SparePartsDTO;
import model.entity.SparePartsEntity;
import ropository.SparePartsManagementRepository;

import java.util.List;

public class SparePartsManagementService {

    SparePartsManagementRepository repository = new SparePartsManagementRepository();

    public String generateId(boolean b) {

        if (b) {
           String maxId = repository.getLastId();

            int nextId = 1;
            if (maxId != null) {
                nextId = Integer.parseInt(maxId.substring(1)) + 1;
            }
            String newCustomerId = String.format("S%03d", nextId);

            return newCustomerId;
        }
        return "false";

    }

    public void saveSparePartsDetails(SparePartsDTO sparePartsDTO) {

        repository.saveSpareDetails(sparePartsDTO);
    }

    public ObservableList<SparePartsDTO> loadTable() {

        ObservableList<SparePartsDTO> partsDTOS = FXCollections.observableArrayList();

       List<SparePartsEntity> sparePartsEntityList = repository.getTableDetails();

       for (SparePartsEntity sparePartsEntity : sparePartsEntityList) {
           SparePartsDTO sparePartsDTO = new SparePartsDTO();
           sparePartsDTO.setPartId(sparePartsEntity.getPartId());
           sparePartsDTO.setPartName(sparePartsEntity.getPartName());
           sparePartsDTO.setCategory(sparePartsEntity.getCategory());
           sparePartsDTO.setCompatibleDevice(sparePartsEntity.getCompatibleDevice());
           sparePartsDTO.setUnitPrice(sparePartsEntity.getUnitPrice());
           sparePartsDTO.setStockQuantity(sparePartsEntity.getStockQuantity());
           sparePartsDTO.setReorderLevel(sparePartsEntity.getReorderLevel());
                   if (sparePartsEntity.getStockQuantity() == 0) {
                       sparePartsDTO.setStatus("Out of Stock");
                   } else if (sparePartsEntity.getStockQuantity() > sparePartsEntity.getReorderLevel()) {
                       sparePartsDTO.setStatus("In Stock");
                   }else {
                       sparePartsDTO.setStatus("Low Stock");
                   }
                partsDTOS.add(sparePartsDTO);
       }
       return partsDTOS;
    }


    public void updatePartsDetails(SparePartsDTO sparePartsDTO) {
        repository.updateDetails(sparePartsDTO);
    }

    public boolean restockPart(SparePartsDTO sparePartsDTO) {

        if (repository.saveStockParts(sparePartsDTO)) {
            return true;
        }
        return false;
    }
}
