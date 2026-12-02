package service;

import ropository.CustomerRepository;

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
}
