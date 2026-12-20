package ropository;

import org.hibernate.Session;
import ropository.db.HibernateUtil;

import java.util.List;

public class RepairHistoryViewRepository {

    Session session = HibernateUtil.getSession();

    public List<Object[]> getAllSpareParts(String repairId) {

        String HQL = "SELECT rp,sp.partName FROM RepairPartsEntity rp JOIN SparePartsEntity sp ON sp.partId = rp.partId WHERE rp.repairId = :repairId";

        try {

            List<Object[]> resultList = session.createQuery(HQL, Object[].class)
                    .setParameter("repairId",repairId)
                    . getResultList();

            return resultList;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Object[]> getAllInvoiceDetails(String repairId) {
        String HQL = "SELECT i,p.paymentMethod FROM InvoiceEntity i JOIN PaymentEntity p ON p.invoiceId = i.invoiceId WHERE i.repairId = :repairId";

        try {
           return session.createQuery(HQL, Object[].class)
                   .setParameter("repairId",repairId)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
