package service;

import model.dto.ReportsDTO;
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
}
