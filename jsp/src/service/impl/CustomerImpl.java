package service.impl;

import DTO.CustomerDTO;
import service.CustomerService;

public class CustomerImpl implements CustomerService {
    @Override
    public void validateAndSave(CustomerDTO customerDTO) {
        System.out.println("customer service invoked");
    }
}
