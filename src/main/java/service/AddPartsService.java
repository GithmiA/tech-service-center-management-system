package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.RepairAllocationDTO;
import model.dto.RepairPartsDTO;
import model.dto.SparePartsDTO;
import model.entity.SparePartsEntity;
import ropository.AddPartsRepository;

import java.math.BigDecimal;
import java.util.List;

public class AddPartsService {

    AddPartsRepository addPartsRepository = new AddPartsRepository();

    public ObservableList<SparePartsDTO> getAllSpareParts() {

        ObservableList<SparePartsDTO> sparePartsDTOS = FXCollections.observableArrayList();

        try {
            List<SparePartsEntity> sparePartsEntityList = addPartsRepository.getAllSpareParts();

            for (SparePartsEntity sparePartsEntity : sparePartsEntityList) {

                SparePartsDTO sparePartsDTO = new SparePartsDTO();

                sparePartsDTO.setPartId(sparePartsEntity.getPartId());
                sparePartsDTO.setPartName(sparePartsEntity.getPartName());

                sparePartsDTOS.add(sparePartsDTO);
            }
            return sparePartsDTOS;

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    public SparePartsDTO getSpareParts(String partId) {

        SparePartsDTO sparePartsDTO = new SparePartsDTO();

        SparePartsEntity sparePartsEntity = addPartsRepository.getSpareParts(partId);

        if (sparePartsEntity != null) {

            sparePartsDTO.setPartId(sparePartsEntity.getPartId());
            sparePartsDTO.setPartName(sparePartsEntity.getPartName());
            sparePartsDTO.setUnitPrice(sparePartsEntity.getUnitPrice());
            sparePartsDTO.setStockQuantity(sparePartsEntity.getStockQuantity());
        }
        return sparePartsDTO;
    }

    public BigDecimal calculateLineTotal(Integer quantity, BigDecimal unitPrice) {
        BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
        return lineTotal;

    }

    public boolean saveSparePartsDetails(String repairId,ObservableList<RepairPartsDTO> repairDTOS) {

        Boolean results = addPartsRepository.saveSpareParts(repairId,repairDTOS);
        return results;
    }

    public void updateStock(String repairId, ObservableList<RepairPartsDTO> repairDTOS) {
        addPartsRepository.updateStock(repairId,repairDTOS);

    }

}
