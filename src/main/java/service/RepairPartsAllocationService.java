package service;

import ropository.RepairPartsAllocationRepository;

public class RepairPartsAllocationService {

    RepairPartsAllocationRepository repository = new RepairPartsAllocationRepository();

    public void loadTable() {
        repository.getRepairDetails();
    }
}
