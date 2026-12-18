
package Sportsmeet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User u = new User(username, password, email);

        UserDAO dao = new UserDAO();

        out.println("<html><body style='font-family:Arial;background:#eaf2f8;'>");
        out.println("<div style='background:white;width:400px;padding:25px;"
                  + "margin:50px auto;border-radius:10px;'>");

        if (dao.register(u)) {

            out.println("<h2>Sign-up Successful!</h2>");
            out.println("<p>Sports Meet account created successfully.</p>");
            out.println("<a href='login.html'>Login Here</a>");

        } else {

            out.println("<h2>Registration Failed</h2>");
            out.println("<p>Username already exists or database error occurred.</p>");
            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>");

        out.println("</div></body></html>");
    }
}
