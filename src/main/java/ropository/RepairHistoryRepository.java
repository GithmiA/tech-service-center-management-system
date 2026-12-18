package ropository;

import org.hibernate.Session;
import ropository.db.HibernateUtil;

import java.util.List;

public class RepairHistoryRepository {

    Session session = HibernateUtil.getSession();

    public List<Object[]> getTableDetails() {

        String HQL = "SELECT c, i.grandTotal, r " +
                "FROM RepairEntity r " +
                "JOIN CustomerEntity c ON r.customerId = c.customerId " +
                "LEFT JOIN InvoiceEntity i ON r.repairId = i.repairId";

        try {
            return session.createQuery(HQL, Object[].class)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
