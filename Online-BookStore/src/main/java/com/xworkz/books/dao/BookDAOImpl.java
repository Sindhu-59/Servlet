package com.xworkz.books.dao;

import com.xworkz.books.DBConst;
import com.xworkz.books.dto.BooksDTO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BookDAOImpl implements BookDAO{
    @Override
    public void save(BooksDTO booksDTO) {

        String sql="Insert into books(title,author,price,category)values(?,?,?,?)";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection= DriverManager.getConnection(DBConst.URL.getProperty(),DBConst.Username.getProperty(), DBConst.secret.getProperty());
        PreparedStatement preparedStatement=connection.prepareStatement(sql);
        preparedStatement.setString(1,booksDTO.getTitle());
        preparedStatement.setString(2,booksDTO.getAuthor());
        preparedStatement.setDouble(3,booksDTO.getPrice());
        preparedStatement.setString(4,booksDTO.getCategory());

        int rows= preparedStatement.executeUpdate();
            System.out.println("Rows"+rows);

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
