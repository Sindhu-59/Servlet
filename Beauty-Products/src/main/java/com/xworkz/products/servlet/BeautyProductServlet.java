package com.xworkz.products.servlet;

import com.xworkz.products.dto.BeautyProductDTO;
import com.xworkz.products.exception.DataInvalidException;
import com.xworkz.products.service.BeautyProductService;
import com.xworkz.products.service.BeautyProductServiceImpl;
import com.xworkz.products.utility.Validation;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/beauty",loadOnStartup = 1)
public class BeautyProductServlet extends HttpServlet {

    private BeautyProductService beautyProductService=new BeautyProductServiceImpl();
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id=req.getParameter("id");
        String name=req.getParameter("name");
        String brand=req.getParameter("brand");
        String price=req.getParameter("price");
        String category=req.getParameter("category");
        String description=req.getParameter("description");

        try{
            BeautyProductDTO beautyProductDTO=new BeautyProductDTO(Validation.parseIntSafe(id),name,brand,Validation.parseDoubleSafe(price),category,description);
            beautyProductService.validateAndSave(beautyProductDTO);
            req.setAttribute("id",id);
            req.setAttribute("name",name);
            req.setAttribute("brand",brand);
            req.setAttribute("price",price);
            req.setAttribute("category",category);
            req.setAttribute("description",description);
            req.setAttribute("successMessage","data saved successfully");
            req.getRequestDispatcher("BeautyProductResult.jsp").forward(req,resp);
        }catch(DataInvalidException e){
            req.setAttribute("errorMessage","Not saved");
            e.printStackTrace();

        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Get method");
        req.getRequestDispatcher("BeautyProduct.jsp").forward(req,resp);
    }
}

