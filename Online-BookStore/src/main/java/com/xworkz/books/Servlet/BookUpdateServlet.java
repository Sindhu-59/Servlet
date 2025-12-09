package com.xworkz.books.Servlet;

import com.xworkz.books.dto.BooksDTO;
import com.xworkz.books.dto.SearchDTO;
import com.xworkz.books.service.BookService;
import com.xworkz.books.service.BookServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

@WebServlet(urlPatterns = "/edit",loadOnStartup = 1)
public class BookUpdateServlet extends HttpServlet {

    private BookService bookService=new BookServiceImpl();
    public BookUpdateServlet()
    {
        System.out.println("Created BookUpdateServlet ");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Running doGet in BookUpdateServlet");
        System.out.println("forwarding to BookUpdate.jsp");
        //get the data from DB
        String mobileNo=req.getParameter("mobileNo");
        SearchDTO searchDTO=new SearchDTO(mobileNo);
        Optional<BooksDTO> optionalBooksDTO= bookService.findByPhone(searchDTO);
        req.setAttribute("editDTO",optionalBooksDTO.get());
        req.getRequestDispatcher("BookUpdate.jsp").forward(req,resp);

    }
}
