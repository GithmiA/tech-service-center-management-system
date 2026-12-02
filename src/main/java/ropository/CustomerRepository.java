package ropository;

import org.hibernate.Session;
import ropository.db.HibernateUtil;

public class CustomerRepository {

    public String getLastCustomerId() {

        Session session = HibernateUtil.getSession();

        String HQL ="SELECT MAX(c.customerId) FROM CustomerEntity c";

        try {
            String maxId = session.createQuery(HQL, String.class)
                    .uniqueResult();
            return maxId;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
