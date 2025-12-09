package com.xworkz.books.service;

import com.xworkz.books.dao.BookDAO;
import com.xworkz.books.dao.BookDAOImpl;
import com.xworkz.books.dto.BooksDTO;
import com.xworkz.books.dto.SearchDTO;
import com.xworkz.books.exception.DataInvalidException;

import java.util.Optional;

public class BookServiceImpl implements BookService{

    private BookDAO bookDAO = new BookDAOImpl();
    @Override
    public void validateAndSave(BooksDTO booksDTO) throws DataInvalidException {
        boolean isInvalid=false;

        if(booksDTO.getId()<=0){
           System.err.println("invalid id");
           isInvalid=true;
        }

        if(booksDTO.getTitle()==null||(booksDTO.getTitle().isEmpty())){
            System.err.println("invalid title");
            isInvalid=true;
        }

        if(booksDTO.getAuthor()==null || (booksDTO.getAuthor().isEmpty())){
            System.err.println("invalid author");
            isInvalid=true;
        }

        if(booksDTO.getPrice()<=0){
            System.err.println("invalid price");
            isInvalid=true;
        }

        if(booksDTO.getCategory()==null || (booksDTO.getCategory().isEmpty())){
            System.err.println("invalid category");
            isInvalid=true;
        }
        if(isInvalid){
            throw new DataInvalidException();
        }else {
            bookDAO.save(booksDTO);
        }
    }

    @Override
    public Optional<BooksDTO> findByPhone(SearchDTO searchDTO) {
        return Optional.empty();
    }
}
