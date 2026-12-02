package ropository;

import model.dto.CustomerDTO;
import model.entity.CustomerEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import ropository.db.HibernateUtil;

import java.util.List;

public class CustomerRepository {

    Session session = HibernateUtil.getSession();

    public String getLastCustomerId() {

        String HQL ="SELECT MAX(c.customerId) FROM CustomerEntity c";

        try {
            String maxId = session.createQuery(HQL, String.class)
                    .uniqueResult();
            return maxId;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void saveCustomerDetails(CustomerDTO customerDTO) {

        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            CustomerEntity customerEntity = new CustomerEntity(
                    customerDTO.getCustomerId(),
                    customerDTO.getFullName(),
                    customerDTO.getEmail(),
                    customerDTO.getPhoneNumber(),
                    customerDTO.getAddress()
            );
            session.persist(customerEntity);
            transaction.commit();
        } catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Customer Saving failed",e);
        } finally {
            session.close();
        }

    }

    public List <CustomerEntity> getAllCustomer() {

        String HQL = "FROM CustomerEntity";

        try {

            List <CustomerEntity> customerEntityList = session.createQuery(HQL, CustomerEntity.class).getResultList();

            return customerEntityList;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean updateCustomerDetails(CustomerDTO customerDTO) {

        String HQL = "FROM CustomerEntity m WHERE m.customerId = :customer";

        Transaction transaction = session.beginTransaction();

        try {
            CustomerEntity customerEntity = session.createQuery(HQL, CustomerEntity.class)
                    .setParameter("customer",customerDTO.getCustomerId())
                    .uniqueResult();
            if (customerEntity != null) {
                customerEntity.setFullName(customerDTO.getFullName());
                customerEntity.setEmail(customerDTO.getEmail());
                customerEntity.setPhoneNumber(customerDTO.getPhoneNumber());
                customerEntity.setAddress(customerDTO.getAddress());
                transaction.commit();
                return true;
            }
            transaction.rollback();
            return false;

        } catch (Exception e) {
            throw new RuntimeException("Customer Update failed!",e);
        }
    }
}
