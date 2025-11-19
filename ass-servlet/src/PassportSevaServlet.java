import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/passportseva",loadOnStartup = 1)
public class PassportSevaServlet extends GenericServlet {
    public PassportSevaServlet(){
        System.out.println("passportseva created successfully");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        String fullName = servletRequest.getParameter("name");
        String password = servletRequest.getParameter("password");
        String emailId = servletRequest.getParameter("email");
        String dob = servletRequest.getParameter("dob");
        String mobile = servletRequest.getParameter("mobile");

        servletResponse.setContentType("Text/html");
        PrintWriter writer = servletResponse.getWriter();
        writer.println("Data successfully saved");
        writer.println("The name is "+fullName);
        writer.println("<p><b>Email Id : </b>" + emailId + "</p>");
        writer.println("Password:"+password);
        writer.println("Mobile Number:"+mobile);
        writer.println("DOB:"+dob);

    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

}
