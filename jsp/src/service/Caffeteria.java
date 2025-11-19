package service;

import DTO.CaffeteriaDTO;
import com.xworkz.jsp.exception.DataInvalidException;

public interface Caffeteria {
    void validateAndSave(CaffeteriaDTO caffeteriaDTO) throws DataInvalidException;
}
