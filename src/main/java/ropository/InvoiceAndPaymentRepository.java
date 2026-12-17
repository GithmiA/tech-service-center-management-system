package ropository;

import org.hibernate.Session;
import ropository.db.HibernateUtil;

import java.math.BigDecimal;
import java.util.List;

public class InvoiceAndPaymentRepository {

    Session session = HibernateUtil.getSession();

    public List<Object[]> getAllReadyRepairs() {

        String HQL = "SELECT c,r FROM CustomerEntity c JOIN RepairEntity r ON c.customerId = r.customerId WHERE r.status = :status";

        try {

             return session.createQuery(HQL, Object[].class)
                     .setParameter("status","Ready for Collection")
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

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

    public BigDecimal getTotalLineCost(String repairId) {

        String HQL = "SELECT SUM(rp.lineTotal) FROM RepairPartsEntity rp WHERE rp.repairId = :repairId";

        try {
            BigDecimal totalCost = session.createQuery(HQL, BigDecimal.class)
                    .setParameter("repairId",repairId)
                    .getSingleResult();
            return totalCost;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String getLastInvoiceId() {

        String HQL ="SELECT MAX(i.invoiceId) FROM InvoiceEntity i";

        try {
            String maxId = session.createQuery(HQL, String.class)
                    .uniqueResult();
            return maxId;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String generate() {

        String HQL = "SELECT MAX(p.paymentId) FROM PaymentEntity p";

        try {
            String maxId = session.createQuery(HQL, String.class)
                    .uniqueResult();
            return maxId;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
