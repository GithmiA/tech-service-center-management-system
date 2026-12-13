package ropository;

import org.hibernate.Session;
import ropository.db.HibernateUtil;

import java.util.List;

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
}
