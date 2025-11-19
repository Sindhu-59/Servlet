import org.omg.CosNaming.BindingIterator;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/basket",loadOnStartup = 1)
public class BasketServlet extends GenericServlet {

    public BasketServlet(){
        System.out.println("created basketservlet");
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

    @Override
    public void init() throws ServletException {
        super.init();
        System.out.println("run init service");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
    String firstName = servletRequest.getParameter("firstName");
     String lastName=servletRequest.getParameter("lastName");
      String  age=servletRequest.getParameter("age");
    }

}
