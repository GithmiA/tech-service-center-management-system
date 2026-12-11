package ropository;

import model.dto.SparePartsDTO;
import model.entity.CustomerEntity;
import model.entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import ropository.db.HibernateUtil;

import java.util.List;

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

    public List<SparePartsEntity> getTableDetails() {

        String HQL = "FROM SparePartsEntity";

        List<SparePartsEntity> sparePartsEntityList = session.createQuery(HQL,SparePartsEntity.class).getResultList();

        return sparePartsEntityList;

    }

    public boolean updateDetails(SparePartsDTO sparePartsDTO) {

        String HQL = "FROM SparePartsEntity m WHERE m.partId = :partId";

        Transaction transaction = session.beginTransaction();

        try {

           SparePartsEntity sparePartsEntity = session.createQuery(HQL, SparePartsEntity.class)
                    .setParameter("partId",sparePartsDTO.getPartId())
                    .uniqueResult();
           if (sparePartsEntity != null) {
               sparePartsEntity.setPartName( sparePartsDTO.getPartName());
               sparePartsEntity.setCategory(sparePartsDTO.getCategory());
               sparePartsEntity.setCompatibleDevice(sparePartsDTO.getCompatibleDevice());
               sparePartsEntity.setUnitPrice(sparePartsDTO.getUnitPrice());
               sparePartsEntity.setStockQuantity(sparePartsDTO.getStockQuantity());
               sparePartsEntity.setReorderLevel(sparePartsDTO.getReorderLevel());
               transaction.commit();
               return true;
           }
            transaction.rollback();
            return false;

        } catch (Exception e) {
            throw new RuntimeException("Spare Parts Update failed!",e);
        }
    }

    public boolean saveStockParts(SparePartsDTO sparePartsDTO) {
        String HQL = "FROM SparePartsEntity m WHERE m.partId = :partId";

        Transaction transaction = session.beginTransaction();
        try {
            SparePartsEntity sparePartsEntity = session.createQuery(HQL,SparePartsEntity.class)
                    .setParameter("partId",sparePartsDTO.getPartId())
                    .uniqueResult();
            if (sparePartsEntity != null) {
                sparePartsEntity.setStockQuantity(sparePartsDTO.getStockQuantity());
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
