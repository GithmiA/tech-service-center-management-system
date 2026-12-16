package ropository;

import model.entity.RepairPartsEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;
import ropository.db.HibernateUtil;

import java.util.List;
import java.util.Queue;

public class RepairPartsAllocationRepository {

    Session session = HibernateUtil.getSession();

    public List<Object[]> getRepairDetails() {

        String HQL = "SELECT c,r FROM CustomerEntity c JOIN RepairEntity r ON c.customerId = r.customerId";

        try {
            List<Object[]> resultList = session.createQuery(HQL, Object[].class).getResultList();

            return resultList;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Object[]> getRepairPartsDetails() {

        String HQL = "SELECT rp.repairId,SUM(rp.unitPrice),COUNT(rp.partId) FROM RepairPartsEntity rp " +
                "GROUP BY rp.repairId";

       Query<Object[]> result = session.createQuery(HQL, Object[].class);
       return result.list();
    }

    public List<Object[]> getAllRepairParts(String repairId) {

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
}
