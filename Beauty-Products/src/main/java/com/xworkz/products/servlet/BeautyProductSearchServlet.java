package com.xworkz.products.servlet;

import com.xworkz.products.dto.BeautyProductDTO;
import com.xworkz.products.dto.SearchDTO;
import com.xworkz.products.service.BeautyProductService;
import com.xworkz.products.service.BeautyProductServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;


@WebServlet(urlPatterns = "/search", loadOnStartup = 1)
public class BeautyProductSearchServlet extends HttpServlet {

    private final BeautyProductService beautyProductService = new BeautyProductServiceImpl();

    public BeautyProductSearchServlet() {
        System.out.println("beauty product Servlet created");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String submit = req.getParameter("submit");

        if ("clear".equalsIgnoreCase(submit)) {
            req.setAttribute("dto", null);
        } else {
            String name = req.getParameter("name");
            System.out.println("Search requested for name: " + name);

            SearchDTO searchDTO = new SearchDTO(name);

            Optional<BeautyProductDTO> optional = beautyProductService.findByName(searchDTO);

            if (optional.isPresent()) {
                req.setAttribute("dto", optional.get());
            } else {
                req.setAttribute("message", "No record: " + name);
            }
        }

        req.getRequestDispatcher("BeautyProductSearch.jsp").forward(req, resp);
    }
}
