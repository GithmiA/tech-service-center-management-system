package ropository;

import model.entity.SparePartsEntity;
import org.hibernate.Session;
import ropository.db.HibernateUtil;

public class SparePartsManagementRepository {

    public String getLastId() {

        Session session = HibernateUtil.getSession();

        String HQL = "SELECT MAX(s.partId) FROM SparePartsEntity s";

        try {
            String maxId = session.createQuery(HQL, String.class)
                    .uniqueResult();
            return maxId;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
