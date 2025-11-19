import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/irctc",loadOnStartup = 1)
public class IrctcServlet extends GenericServlet {

    public IrctcServlet(){
        System.out.println("created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        String firstName=servletRequest.getParameter("firstName");
        String lastName=servletRequest.getParameter("lastName");
        String mobile=servletRequest.getParameter("mobile");
        String age=servletRequest.getParameter("age");
        String userName=servletRequest.getParameter("username");
        String city=servletRequest.getParameter("city");
        String state=servletRequest.getParameter("state");
        String pincode=servletRequest.getParameter("pincode");

        servletResponse.setContentType("Text/html");
        PrintWriter writer = servletResponse.getWriter();
        writer.println("FirstName"+firstName);
        writer.println("LastName"+lastName);
        writer.println("mobile"+mobile);
        writer.println("User Name"+userName);
        writer.println("Age"+age);
        writer.println("City"+city);
        writer.println("state"+state);
        writer.println("Pincode"+pincode);

    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
}
