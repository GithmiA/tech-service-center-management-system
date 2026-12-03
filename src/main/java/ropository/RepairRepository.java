package ropository;

import model.entity.RepairsEntity;
import org.hibernate.Session;
import ropository.db.HibernateUtil;

public class RepairRepository {

    Session session = HibernateUtil.getSession();

    public String getLastRepairId() {

        String HQL = "SELECT MAX(r.repairId) FROM RepairsEntity r";

        try {
            String maxId = session.createQuery(HQL, String.class).uniqueResult();
            return maxId;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
