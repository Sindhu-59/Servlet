package com.xworkz.books.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Setter
@Getter

public class BooksDTO {

    private int id;
    private String title;
    private String author;
    private double price;
    private String category;
    private String phone;

    public BooksDTO(int id,String title,String author,double price,String category,String phone){
        this.id=id;
        this.title=title;
        this.author=author;
        this.price=price;
        this.category=category;
        this.phone=phone;

    }

    @Override
    public String toString() {
        return "BooksDTO{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BooksDTO booksDTO = (BooksDTO) o;
        return id == booksDTO.id && Double.compare(price, booksDTO.price) == 0 && Objects.equals(title, booksDTO.title) && Objects.equals(author, booksDTO.author) && Objects.equals(category, booksDTO.category) && Objects.equals(phone, booksDTO.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, author, price, category, phone);
    }
}
