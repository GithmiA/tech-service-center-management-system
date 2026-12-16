package ropository;

import javafx.collections.ObservableList;
import model.dto.RepairPartsDTO;
import model.entity.RepairPartsEntity;
import model.entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import ropository.db.HibernateUtil;

import java.util.List;

public class AddPartsRepository {

    Session session = HibernateUtil.getSession();

    public List<SparePartsEntity> getAllSpareParts() {

        String HQL = "FROM SparePartsEntity";

        try {
            List<SparePartsEntity> sparePartsEntityList = session.createQuery(HQL, SparePartsEntity.class).getResultList();
            return sparePartsEntityList;
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    public SparePartsEntity getSpareParts(String partId) {
        String HQL = "FROM SparePartsEntity s WHERE s.partId = :partId";

        try {
            SparePartsEntity sparePartsEntity = session.createQuery(HQL,SparePartsEntity.class)
                    .setParameter("partId",partId)
                    .uniqueResult();
            return sparePartsEntity;

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean saveSpareParts(String repairId,ObservableList<RepairPartsDTO> repairDTOS) {

        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            for (RepairPartsDTO repairPartsDTO : repairDTOS) {

                RepairPartsEntity repairPartsEntity = new RepairPartsEntity();

                repairPartsEntity.setRepairId(repairId);
                repairPartsEntity.setPartId(repairPartsDTO.getPartId());
                repairPartsEntity.setQuantity(repairPartsDTO.getQuantity());
                repairPartsEntity.setUnitPrice(repairPartsDTO.getUnitPrice());
                repairPartsEntity.setLineTotal(repairPartsDTO.getLineTotal());

                session.persist(repairPartsEntity);
            }
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
            return false;
        }
    }

    public void updateStock(String repairId, ObservableList<RepairPartsDTO> repairDTOS) {

        String HQL = "UPDATE SparePartsEntity s SET s.stockQuantity = s.stockQuantity - :quantity" +
                " WHERE s.partId = :partId AND s.stockQuantity >= :quantity";

        Transaction transaction = session.beginTransaction();

        try {

            for (RepairPartsDTO repairPartsDTO : repairDTOS) {
                int updated = session.createMutationQuery(HQL)
                        .setParameter("quantity",repairPartsDTO.getQuantity())
                        .setParameter("partId",repairPartsDTO.getPartId())
                        .executeUpdate();
                if (updated == 0) {
                    throw new RuntimeException(
                            "Insufficient stock for part: " + repairPartsDTO.getPartId()
                    );
                }
            }
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
}
