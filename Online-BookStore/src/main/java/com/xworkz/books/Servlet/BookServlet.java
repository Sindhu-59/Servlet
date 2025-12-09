package com.xworkz.books.Servlet;

import com.xworkz.books.dto.BooksDTO;
import com.xworkz.books.exception.DataInvalidException;
import com.xworkz.books.service.BookService;
import com.xworkz.books.service.BookServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/book",loadOnStartup = 1)
public class BookServlet extends HttpServlet {

    private BookService bookService=new BookServiceImpl();
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id=req.getParameter("id");
        String title=req.getParameter("title");
        String author=req.getParameter("author");
        String price=req.getParameter("price");
        String category=req.getParameter("category");
        String phone=req.getParameter("phone");

        try{
            BooksDTO booksDTO=new BooksDTO(Integer.parseInt(id),title,author,Double.parseDouble(price),category,phone);
            bookService.validateAndSave(booksDTO);
            req.setAttribute("id",id);
            req.setAttribute("title",title);
            req.setAttribute("author",author);
            req.setAttribute("price",price);
            req.setAttribute("category",category);
            req.setAttribute("phone",phone);
            req.getRequestDispatcher("BooksResult.jsp").forward(req,resp);
        }catch(DataInvalidException e){
            e.printStackTrace();

        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Get method");
        req.getRequestDispatcher("BookUpdate.jsp").forward(req,resp);
    }
}
