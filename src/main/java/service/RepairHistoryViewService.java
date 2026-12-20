package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.InvoicePaymentDTO;
import model.dto.RepairPartsDTO;
import model.entity.InvoiceEntity;
import model.entity.RepairPartsEntity;
import ropository.RepairHistoryViewRepository;

import java.util.List;
import java.util.Objects;

public class RepairHistoryViewService {

    RepairHistoryViewRepository repository = new RepairHistoryViewRepository();

    public ObservableList<RepairPartsDTO> loadTable(String repairId) {

        ObservableList<RepairPartsDTO> dtoObservableList = FXCollections.observableArrayList();
        List<Object[]> resultList = repository.getAllSpareParts(repairId);

        for(Object[] rows : resultList) {
            RepairPartsEntity repairPartsEntity = (RepairPartsEntity) rows[0];
            String partName = (String) rows[1];

            RepairPartsDTO dto = new RepairPartsDTO();

            dto.setPartId(repairPartsEntity.getPartId());
            dto.setPartName(partName);
            dto.setQuantity(repairPartsEntity.getQuantity());
            dto.setLineTotal(repairPartsEntity.getLineTotal());
            dto.setUnitPrice(repairPartsEntity.getUnitPrice());

            dtoObservableList.add(dto);
        }
        return dtoObservableList;
    }


    public InvoicePaymentDTO getAllInvoiceDetails(String repairId) {

        List<Object[]> results = repository.getAllInvoiceDetails(repairId);

        InvoicePaymentDTO dto = new InvoicePaymentDTO();

        for(Object[] rows : results) {
            InvoiceEntity invoiceEntity = (InvoiceEntity) rows[0];

            String paymentMethod = (String) rows[1];

            dto.setInvoiceId(invoiceEntity.getInvoiceId());
            dto.setInvoiceDate(invoiceEntity.getInvoiceDate());
            dto.setPaymentMethod(paymentMethod);
            dto.setPaymentStatus(invoiceEntity.getPaymentStatus());
            dto.setServiceChange(invoiceEntity.getServiceChange());
            dto.setPartsTotal(invoiceEntity.getPartsTotal());
            dto.setGrandTotal(invoiceEntity.getGrandTotal());
            dto.setAmountPaid(invoiceEntity.getPaidAmount());
            dto.setBalance(invoiceEntity.getBalance());
        }

        return dto;
    }
}
