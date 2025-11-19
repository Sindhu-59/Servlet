package service.impl;

import DTO.ContactDTO;
import service.ContactService;

public class ContactServiceImpl implements ContactService {
    @Override
    public void validateAndSave(ContactDTO contactDTO) {

        System.out.println("Contact info");
    }
}
