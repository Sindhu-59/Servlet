package com.xworkz.products.service;

import com.xworkz.products.dto.SearchDTO;
import com.xworkz.products.dao.BeautyProductDAO;
import com.xworkz.products.dao.BeautyProductDAOImpl;
import com.xworkz.products.dto.BeautyProductDTO;
import com.xworkz.products.exception.DataInvalidException;

import java.util.Optional;

public class BeautyProductServiceImpl implements BeautyProductService {

    private BeautyProductDAO beautyProductDAO = new BeautyProductDAOImpl();

        @Override
        public boolean validateAndSave(BeautyProductDTO beautyProductDTO) throws DataInvalidException {

            boolean isInvalid = false;
            if (beautyProductDTO.getName() == null || beautyProductDTO.getName().isEmpty()) {
                System.err.println("Invalid title");
                isInvalid = true;
            }

            if (beautyProductDTO.getBrand() == null || beautyProductDTO.getBrand().isEmpty()) {
                System.err.println("Invalid author");
                isInvalid = true;
            }

            if (beautyProductDTO.getPrice() <= 0) {
                System.err.println("Invalid price");
                isInvalid = true;
            }

            if (beautyProductDTO.getCategory() == null || beautyProductDTO.getCategory().isEmpty()) {
                System.err.println("Invalid category");
                isInvalid = true;
            }

            if (beautyProductDTO.getDescription() == null || beautyProductDTO.getDescription().isEmpty()) {
                System.err.println("Invalid description");
                isInvalid = true;
            }

            if (isInvalid) {
                throw new DataInvalidException("Invalid data");
            }

            return beautyProductDAO.save(beautyProductDTO);
        }


    @Override
    public Optional<BeautyProductDTO> findByName(SearchDTO searchDTO){
        return beautyProductDAO.findByName(searchDTO.getName());
    }



}
