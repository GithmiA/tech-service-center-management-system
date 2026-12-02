package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.CustomerDTO;
import model.entity.CustomerEntity;
import ropository.CustomerRepository;

import java.util.List;

public class CustomerService {

    CustomerRepository customerRepository = new CustomerRepository();

    public String generateId(boolean b) {

        if (b) {
            String maxId = customerRepository.getLastCustomerId();
            int nextId = 1;
            if (maxId != null) {
                 nextId = Integer.parseInt(maxId.substring(1)) + 1;
            }
            String newCustomerId = String.format("C%03d", nextId);
            return newCustomerId;
        }
        return "false";
    }

    public void saveCustomerDetails(CustomerDTO customerDTO) {

        customerRepository.saveCustomerDetails(customerDTO);
    }

    public ObservableList<CustomerDTO> loadTable() {

        ObservableList<CustomerDTO> customers = FXCollections.observableArrayList();


        try {
            List <CustomerEntity> customerEntityList = customerRepository.getAllCustomer();

            for (CustomerEntity customerEntity : customerEntityList) {
                CustomerDTO customerDTO = new CustomerDTO();

                customerDTO.setCustomerId(customerEntity.getCustomerId());
                customerDTO.setFullName(customerEntity.getFullName());
                customerDTO.setEmail(customerEntity.getEmail());
                customerDTO.setPhoneNumber(customerEntity.getPhoneNumber());
                customerDTO.setAddress(customerEntity.getAddress());

                customers.add(customerDTO);
            }
            return customers;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }

    public void updateCustomerDetails(CustomerDTO customerDTO) {

        customerRepository.updateCustomerDetails(customerDTO);
    }
}
