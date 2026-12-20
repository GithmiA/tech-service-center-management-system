package ropository;

import model.dto.InvoicePaymentDTO;
import model.entity.InvoiceEntity;
import model.entity.PaymentEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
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

    public boolean saveInvoiceAndPayment(InvoicePaymentDTO dto) {

        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            InvoiceEntity invoiceEntity = new InvoiceEntity();
            PaymentEntity paymentEntity = new PaymentEntity();

            invoiceEntity.setInvoiceId(dto.getInvoiceId());
            invoiceEntity.setRepairId(dto.getRepairId());
            invoiceEntity.setInvoiceDate(dto.getInvoiceDate());
            invoiceEntity.setPartsTotal(dto.getPartsTotal());
            invoiceEntity.setServiceChange(dto.getServiceChange());
            invoiceEntity.setGrandTotal(dto.getGrandTotal());
            invoiceEntity.setPaymentStatus(dto.getPaymentStatus());
            invoiceEntity.setPaidAmount(dto.getAmountPaid());
            invoiceEntity.setBalance(dto.getBalance());

            paymentEntity.setPaymentId(dto.getPaymentId());
            paymentEntity.setInvoiceId(dto.getInvoiceId());
            paymentEntity.setAmountPaid(dto.getAmountPaid());
            paymentEntity.setPaymentMethod(dto.getPaymentMethod());
            paymentEntity.setPaymentDate(dto.getPaymentDate());
            paymentEntity.setChangeAmount(dto.getChangeAmount());

            session.persist(invoiceEntity);
            session.persist(paymentEntity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
                return false;
            }
            throw new RuntimeException("Payment Process Failed!",e);
        }
    }

    public void UpdateRepairStatus(String repairId) {

        String HQL = "UPDATE RepairEntity r SET r.status = :status WHERE r.repairId = :repairId";

        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            session.createMutationQuery(HQL)
                    .setParameter("status","Collected")
                    .setParameter("repairId",repairId)
                    .executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public Object[] getInvoiceDetails(String repairId) {

        String HQL = "SELECT i.invoiceId,i.invoiceDate,i.balance FROM InvoiceEntity i WHERE i.repairId = :repairId";

        try {
            Object[] result = session.createQuery(HQL, Object[].class)
                    .setParameter("repairId",repairId)
                    .uniqueResult();
            if (result == null) {
                return null;
            } else {
                return result;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Boolean updateInvoice(InvoicePaymentDTO dto) {

        String HQL = "FROM InvoiceEntity i WHERE i.repairId = :repairId";

        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();
            InvoiceEntity invoice = session.createQuery(HQL, InvoiceEntity.class)
                    .setParameter("repairId",dto.getRepairId())
                    .uniqueResult();
            if (invoice == null) {
                return false;
            }
            invoice.setPaymentStatus(dto.getPaymentStatus());
            invoice.setPaidAmount(dto.getAmountPaid());
            invoice.setBalance(dto.getBalance());

            session.merge(invoice);
            transaction.commit();
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Boolean savePayment(InvoicePaymentDTO dto) {

        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            PaymentEntity paymentEntity = new PaymentEntity();

            paymentEntity.setPaymentId(dto.getPaymentId());
            paymentEntity.setInvoiceId(dto.getInvoiceId());
            paymentEntity.setAmountPaid(dto.getAmountPaid());
            paymentEntity.setPaymentMethod(dto.getPaymentMethod());
            paymentEntity.setPaymentDate(dto.getPaymentDate());
            paymentEntity.setChangeAmount(dto.getChangeAmount());

            session.persist(paymentEntity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
                return false;
            }
            throw new RuntimeException("Payment Process Failed!",e);
        }

    }
}
