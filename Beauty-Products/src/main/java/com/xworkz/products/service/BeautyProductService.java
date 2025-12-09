package com.xworkz.products.service;

import com.xworkz.products.dto.SearchDTO;
import com.xworkz.products.dto.BeautyProductDTO;
import com.xworkz.products.exception.DataInvalidException;

import java.util.Optional;

public interface BeautyProductService {
    boolean validateAndSave(BeautyProductDTO beautyProductDTO) throws DataInvalidException;

    default Optional<BeautyProductDTO> findByName(SearchDTO searchDTO){
        return Optional.empty();
    }

}

