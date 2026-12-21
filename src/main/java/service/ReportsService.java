package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.SparePartsDTO;
import ropository.ReportsRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ReportsService {

    ReportsRepository repository = new ReportsRepository();

    public BigDecimal getTotalRevenue(LocalDate fromDate, LocalDate toDate) {

      return repository.getRevenue(fromDate,toDate);

    }

    public BigDecimal getTotalServiceChange(LocalDate fromDate, LocalDate toDate) {
        return repository.getTotalServiceChange(fromDate,toDate);
    }

    public Long getCompletedRepairs(LocalDate fromDate, LocalDate toDate) {
        return repository.countCompletedRepairs(fromDate,toDate);
    }

    public Long getSparParts() {
        return repository.getSparPartsDetails();
    }

    public ObservableList<SparePartsDTO> loadTable() {

        ObservableList<SparePartsDTO> list = FXCollections.observableArrayList();

        repository.getLowStockSpareParts();
    }
}
