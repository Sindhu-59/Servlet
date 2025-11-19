import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.awt.*;
import java.io.IOException;
@WebServlet(urlPatterns = "/window",loadOnStartup = 1)
public class WindowServlet extends GenericServlet {
    public WindowServlet(){
        System.out.println("created windowservlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

    }
}
