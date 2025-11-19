
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns ="/flight",loadOnStartup = 1)
public class FlightServlet extends HttpServlet {
    public FlightServlet(){
        System.out.println("The Flight Servlet");
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("The Flight Servlet initiated");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String destination = req.getParameter("destination");
        String comment = req.getParameter("comment");
        String seatType = req.getParameter("seatType");

        Cookie[] cookie = req.getCookies();
        if(cookie==null || cookie.length<1){
            throw new IllegalArgumentException("cookie is there go to index page and create cookie");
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
        out.println("<title>Flight Booking Confirmation</title>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("</head>");
        out.println("<body style='background-color: #e9f7ff;'>");

        out.println("<div class='container mt-5'>");
        out.println("<div class='card shadow p-4'>");
        out.println("<h2 class='text-center text-primary mb-3'>Flight Ticket Confirmation</h2>");
        out.println("<pre style='font-size: 16px;'>");
        out.println("Passenger Name: " + name);
        out.println("Email: " + email);
        out.println("Destination: " + destination);
        out.println("Special Requests: " + comment);
        out.println("Seat Type: " + seatType);
        out.println("</pre>");
        out.println("<div class='text-center mt-3'>");
        out.println("<a href='Flight.html' class='btn btn-outline-primary'>Book Another Ticket</a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");
        out.println("<a href='Flight.html' class='btn btn-outline-danger'>Book Again</a>");
        out.println("</body>");
        out.println("</html>");
    }
}