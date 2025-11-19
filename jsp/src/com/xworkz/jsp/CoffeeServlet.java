package com.xworkz.jsp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet(urlPatterns="/yahoo",loadOnStartup = 1)
public class CoffeeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String type=req.getParameter("type");
        String price=req.getParameter("price");
        String farmer=req.getParameter("farmer");
        String quantity=req.getParameter("quantity");
        String location=req.getParameter("location");

        Cookie[] cookie = req.getCookies();
        if(cookie == null || cookie.length==0){
            throw new IllegalArgumentException("There is no cookie found");
        }
        else {
            for (Cookie cookie1 : cookie) {
                System.out.println("the name of the cookie is" + cookie1.getName() + "the vale of the cookie is" + cookie1.getValue());
            }
        }
        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();
        writer.println("<html>");
        writer.println("<head>");
        writer.println("Coffee Servlet");
        writer.println("</head>");
        writer.println("<body>");
        writer.println("<div>");
        writer.println("type"+type);
        writer.println("price"+price);
        writer.println("farmer"+farmer);
        writer.println("quantity"+quantity);
        writer.println("location"+location);
        writer.println("</div>");
        writer.println("</body>");
        writer.println("</html>");

        req.setAttribute("Type",type);
        req.setAttribute("Price",price);
        req.setAttribute("Farmer",farmer);
        req.setAttribute("Quantity",quantity);
        req.setAttribute("Location",location);
        req.getRequestDispatcher("CoffeeResult.jsp").forward(req,resp);
        }
}
