package com.xworkz.jsp;

import DTO.CaffeteriaDTO;
import com.xworkz.jsp.exception.DataInvalidException;
import service.Caffeteria;
import service.impl.CaffeteriaImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet(urlPatterns = "/cafe",loadOnStartup = 1)
public class CaffeteriaServlet extends HttpServlet {

    private Caffeteria caffeteria = new CaffeteriaImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name=req.getParameter("name");
        String location=req.getParameter("location");
        String Type=req.getParameter("type");
        String price =req.getParameter("price");
        String FranchiseName=req.getParameter("FranchiseName");
        String GstNo=req.getParameter("GstNo");

        CaffeteriaDTO caffeteriaDTO =new CaffeteriaDTO(name,location,Type,Double.parseDouble(price),FranchiseName,Integer.parseInt(GstNo));

        caffeteria.validateAndSave(caffeteriaDTO);
        try {
            req.setAttribute("name", name);
            req.setAttribute("Type", Type);
            req.setAttribute("location", location);
            req.setAttribute("price", price);
            req.setAttribute("FranchiseName", FranchiseName);
            req.setAttribute("GstNo", GstNo);
            req.setAttribute("successMessage","Data saved successfully");
        }catch (DataInvalidException e){
            System.err.println("Data is invalid ");
            req.setAttribute("errorMessage","Data is not saved successfully");
        }
        req.getRequestDispatcher("Caffeteria.jsp").forward(req,resp);

    }
}
