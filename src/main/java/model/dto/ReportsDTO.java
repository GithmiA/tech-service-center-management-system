package model.dto;

import java.math.BigDecimal;

public class ReportsDTO {

    private BigDecimal totalRevenue;
    private BigDecimal totalServiceChange;

    public ReportsDTO() {
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public BigDecimal getTotalServiceChange() {
        return totalServiceChange;
    }

    public void setTotalServiceChange(BigDecimal totalServiceChange) {
        this.totalServiceChange = totalServiceChange;
    }
}
