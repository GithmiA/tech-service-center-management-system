package service;

import model.dto.SparePartsDTO;
import ropository.SparePartsManagementRepository;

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
}
