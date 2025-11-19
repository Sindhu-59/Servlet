package service;

import DTO.ContactDTO;

public interface ContactService {
    void validateAndSave(ContactDTO contactDTO);
}
