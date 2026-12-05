package ropository;

import model.dto.RepairDTO;
import model.entity.RepairsEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import ropository.db.HibernateUtil;

import java.util.List;

public class RepairManagementRepository {

    Session session = HibernateUtil.getSession();

    public List<Object[]> getAllRepairs() {

        String HQL = "SELECT r, c.fullName\n" +
                "    FROM RepairsEntity r\n" +
                "    JOIN CustomerEntity c\n" +
                "    ON r.customerId = c.customerId";

        try {
            List<Object[]> repairsEntities = session.createQuery(HQL, Object[].class).getResultList();

            return repairsEntities;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean updateDetails(RepairDTO repairDTO) {

        String HQL = "FROM RepairsEntity r WHERE r.repairId = :repairId";

        Transaction transaction = session.beginTransaction();

        try {

            RepairsEntity repairsEntity = session.createQuery(HQL, RepairsEntity.class)
                    .setParameter("repairId",repairDTO.getRepairId())
                    .uniqueResult();

            if (repairsEntity != null) {

                repairsEntity.setDiagnosis(repairDTO.getDiagnosis());
                repairsEntity.setStatus(repairDTO.getStatus());
                repairsEntity.setTechnicianNotes(repairDTO.getTechnicianNotes());
                repairsEntity.setEstimatedServiceCharge(repairDTO.getEstimatedServiceCharge());

                transaction.commit();
                return true;
            }
            transaction.rollback();
            return false;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
