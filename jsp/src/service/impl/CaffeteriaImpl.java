package service.impl;

import DTO.CaffeteriaDTO;
import com.xworkz.jsp.exception.DataInvalidException;
import service.Caffeteria;

public class CaffeteriaImpl implements Caffeteria {
    @Override
    public void validateAndSave(CaffeteriaDTO caffeteriaDTO) throws DataInvalidException {
        System.out.println("Caffeteria method is implemented");
        System.out.println(caffeteriaDTO);

        throw new DataInvalidException();
    }
}
