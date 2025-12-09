package com.xworkz.products.dao;

import com.xworkz.products.dto.BeautyProductDTO;

import java.util.Optional;

public interface BeautyProductDAO {

    boolean save(BeautyProductDTO beautyProductDTO);

    Optional<BeautyProductDTO> findByName(String name);

}
