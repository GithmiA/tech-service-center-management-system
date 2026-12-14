package ropository;

import javafx.collections.ObservableList;
import model.dto.RepairPartsDTO;
import model.entity.SparePartsEntity;
import org.hibernate.Session;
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

    public void saveSpareParts(ObservableList<RepairPartsDTO> repairDTOS) {


    }
}
