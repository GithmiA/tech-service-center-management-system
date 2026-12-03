package ropository;

import model.entity.RepairsEntity;
import org.hibernate.Session;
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
}
