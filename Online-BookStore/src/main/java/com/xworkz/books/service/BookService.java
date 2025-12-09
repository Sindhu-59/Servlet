package com.xworkz.books.service;

import com.xworkz.books.dto.BooksDTO;
import com.xworkz.books.dto.SearchDTO;
import com.xworkz.books.exception.DataInvalidException;

import java.util.Optional;

public interface BookService {
    void validateAndSave(BooksDTO booksDTO) throws DataInvalidException;

    Optional<BooksDTO> findByPhone(SearchDTO searchDTO);
}
