package com.xworkz.jsp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet(urlPatterns="/land",loadOnStartup=1)
public class CoffeeLandServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String SizeByAcre = req.getParameter("SizeByAcre");
        String TotalPlants=req.getParameter("TotalPlants") ;
        String Yeild=req.getParameter("Yeild");
        String Expenditure=req.getParameter("Expenditure");
        String ProfitMade=req.getParameter("ProfitMade");
        String FertilizerQuantityUsed=req.getParameter("FertilizerQuantityUsed");
        String  CoffeeLandResult=req.getParameter("CoffeeLandResult");

        req.setAttribute("SizeByAcre",SizeByAcre);
        req.setAttribute("TotalPlants",TotalPlants);
        req.setAttribute("Yeild",Yeild);
        req.setAttribute("Expenditure",Expenditure);
        req.setAttribute("ProfitMade",ProfitMade);
        req.setAttribute("FertilizerQuantityUsed",FertilizerQuantityUsed);
        req.setAttribute("CoffeeLandResult",CoffeeLandResult);
        req.getRequestDispatcher("CoffeeLand.jsp").forward(req,resp);
    }
}
