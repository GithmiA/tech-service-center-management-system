package ropository;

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

        String HQL = "SELECT COALESCE(SUM(i.serviceChange),0) FROM InvoiceEntity i ";

        return session.createQuery(HQL,BigDecimal.class)
                .setParameter("fromDate",fromDate)
                .setParameter("toDate",toDate)
                .getSingleResult();
    }
}
