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

@WebServlet(urlPatterns = "update", loadOnStartup = 1)
public class BeautyProductUpdateServlet extends HttpServlet {

    private BeautyProductService beautyProductService = new BeautyProductServiceImpl();

    public BeautyProductUpdateServlet() {
        System.out.println("Created update Servlet");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("Running doGet in product UpdateServlet");
        System.out.println("forwarding to BeautyProductUpdate.jsp");

        String name= req.getParameter("name");

        SearchDTO searchDTO = new SearchDTO(name);

        Optional<BeautyProductDTO> optionalDTO = beautyProductService.findByName(searchDTO);

        if (optionalDTO.isPresent()) {
            req.setAttribute("editDTO", optionalDTO.get());
            req.getRequestDispatcher("BeautyProductUpdate.jsp").forward(req, resp);
        } else {
            req.setAttribute("message", "No product found with name: " + name);
            req.getRequestDispatcher("BeautyProductUpdate.jsp").forward(req, resp);
        }
    }
}
