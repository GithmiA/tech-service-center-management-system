package service;

import ropository.RepairRepository;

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
}
