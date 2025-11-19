package service;

import DTO.CustomerDTO;

public interface CustomerService {
    void validateAndSave(CustomerDTO customerDTO);
}
