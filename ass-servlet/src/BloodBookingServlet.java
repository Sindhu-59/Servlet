
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/blood", loadOnStartup = 1)
public class BloodBookingServlet extends HttpServlet {

    public BloodBookingServlet() {
        System.out.println("BloodBookingServlet object created");
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("BloodBookingServlet initialized");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String phone = req.getParameter("phone");
        String bloodGroup = req.getParameter("bloodGroup");
        String hospital = req.getParameter("hospital");
        String urgency = req.getParameter("urgency");

        Cookie[] cookie = req.getCookies();
        if(cookie==null || cookie.length<1){
            System.out.println("cookie is there go to index page and create cookie");
        }
        else{
            for(Cookie cookie1:cookie){
                System.out.println("time name of the cookie is"+cookie1.getName()+"the value of cookie is"+ cookie1.getValue());
            }
        }

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Blood Booking Confirmation</title>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("</head>");
        out.println("<body style='background-color:#fdecea;'>");

        out.println("<div class='container mt-5'>");
        out.println("<div class='card shadow p-4'>");
        out.println("<h3 class='text-center text-danger mb-3'>Blood Booking Confirmation</h3>");
        out.println("<pre style='font-size: 16px;'>");
        out.println("Name        : " + name);
        out.println("Phone       : " + phone);
        out.println("Blood Group : " + bloodGroup);
        out.println("Hospital    : " + hospital);
        out.println("Urgency     : " + urgency);
        out.println("</pre>");
        out.println("<div class='text-center mt-3'>");
        out.println("<a href='blood.html' class='btn btn-outline-danger'>Book Again</a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
        out.close();
    }
}