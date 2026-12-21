package ropository;

import model.entity.SparePartsEntity;
import org.hibernate.Session;
import ropository.db.HibernateUtil;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ReportsRepository {

    Session session = HibernateUtil.getSession();

    public BigDecimal getRevenue(LocalDate fromDate, LocalDate toDate) {

        String HQL = "SELECT COALESCE(SUM(p.amountPaid - p.changeAmount),0) FROM PaymentEntity p " +
                "WHERE p.paymentDate BETWEEN :fromDate AND :toDate";

        return session.createQuery(HQL,BigDecimal.class)
                .setParameter("fromDate",fromDate)
                .setParameter("toDate",toDate)
                .getSingleResult();
    }

    public BigDecimal getTotalServiceChange(LocalDate fromDate, LocalDate toDate) {

        String HQL = "SELECT COALESCE(SUM(i.serviceChange),0) FROM InvoiceEntity i WHERE EXISTS (" +
                "SELECT p.invoiceId FROM PaymentEntity p WHERE p.invoiceId = i.invoiceId " +
                "AND p.paymentDate BETWEEN :fromDate AND :toDate)";

        return session.createQuery(HQL,BigDecimal.class)
                .setParameter("fromDate",fromDate)
                .setParameter("toDate",toDate)
                .getSingleResult();
    }

    public Long countCompletedRepairs(LocalDate fromDate, LocalDate toDate) {

        String HQL = "SELECT COUNT(i.repairId) FROM InvoiceEntity i WHERE EXISTS (" +
                "SELECT p.invoiceId FROM PaymentEntity p WHERE p.invoiceId = i.invoiceId " +
                "AND p.paymentDate BETWEEN :fromDate AND :toDate)";

        return session.createQuery(HQL,Long.class)
                .setParameter("fromDate",fromDate)
                .setParameter("toDate",toDate)
                .getSingleResult();
    }

    public Long getSparPartsDetails() {

        String HQL = "SELECT COUNT(s) FROM SparePartsEntity s WHERE s.stockQuantity <= s.reorderLevel";

        return session.createQuery(HQL, Long.class)
                .getSingleResult();

    }

    public void getLowStockSpareParts() {

        String HQL = "FROM SparePartsEntity s WHERE s.stockQuantity <= s.reorderLevel";

        session.createQuery(HQL, SparePartsEntity.class)
                .uniqueResult();
    }
}
