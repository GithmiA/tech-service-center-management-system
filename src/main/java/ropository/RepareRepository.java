package ropository;

import model.dto.RepareDTO;
import model.entity.CustomerEntity;
import model.entity.ReparesEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import ropository.db.HibernateUtil;

import java.util.List;

public class RepareRepository {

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

    public List<CustomerEntity> getAllCustomer() {
        String HQL = "FROM CustomerEntity";

        try {
            List<CustomerEntity> customerEntityList = session.createQuery(HQL, CustomerEntity.class).getResultList();
            return customerEntityList;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void saveDevice(RepareDTO repairDTO) {

        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            ReparesEntity repairsEntity = new ReparesEntity(
                    repairDTO.getRepairId(),
                    repairDTO.getCustomerId(),
                    repairDTO.getDeviceType(),
                    repairDTO.getBrand(),
                    repairDTO.getModel(),
                    repairDTO.getSerialNumber(),
                    repairDTO.getReportedFault(),
                    repairDTO.getReceivedDate(),
                    repairDTO.getEstimatedCompletionDate(),
                    repairDTO.getTechnician(),
                    repairDTO.getEstimatedServiceCharge(),
                    repairDTO.getStatus()
            );
            session.persist(repairsEntity);
            transaction.commit();
        } catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Device Registration Failed!",e);
        } finally {
            session.close();
        }
    }
}
