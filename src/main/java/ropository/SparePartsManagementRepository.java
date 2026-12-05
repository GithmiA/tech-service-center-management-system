package ropository;

import model.dto.SparePartsDTO;
import model.entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import ropository.db.HibernateUtil;

public class SparePartsManagementRepository {

    Session session = HibernateUtil.getSession();

    public String getLastId() {

        String HQL = "SELECT MAX(s.partId) FROM SparePartsEntity s";

        try {
            String maxId = session.createQuery(HQL, String.class)
                    .uniqueResult();
            return maxId;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void saveSpareDetails(SparePartsDTO sparePartsDTO) {

        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            SparePartsEntity sparePartsEntity = new SparePartsEntity(
                    sparePartsDTO.getPartId(),
                    sparePartsDTO.getPartName(),
                    sparePartsDTO.getCategory(),
                    sparePartsDTO.getCompatibleDevice(),
                    sparePartsDTO.getUnitPrice(),
                    sparePartsDTO.getStockQuantity(),
                    sparePartsDTO.getReorderLevel()
            );
            session.persist(sparePartsEntity);
            transaction.commit();
        } catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Spare Parts Added Failed!",e);
        }

    }
}
