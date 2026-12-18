
package Sportsmeet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<html><body style='font-family:Arial;"
                      + "background:#eaf2f8;'>");

            out.println("<div style='background:white;width:350px;"
                      + "padding:25px;margin:50px auto;'>");

            out.println("<h2>Login Failed!</h2>");
            out.println("<p style='color:red;'>Invalid username or password.</p>");

            out.println("<a href='login.html'>Try Again</a>");

            out.println("<hr>");

            out.println("</div></body></html>");
        }
    }
}
