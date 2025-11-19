package com.xworkz.jsp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet(urlPatterns = "/contact",loadOnStartup=1)
public class ContactServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String Name=req.getParameter("Name");
        String eMail=req.getParameter("eMail");
        String phno=req.getParameter("phno");
        String age=req.getParameter("age");

        req.setAttribute("Name",Name);
        req.setAttribute("email",eMail);
        req.setAttribute("age",age);
        req.setAttribute("phno",phno);
        req.getRequestDispatcher("ContactR.jsp").forward(req,resp);
    }
}
