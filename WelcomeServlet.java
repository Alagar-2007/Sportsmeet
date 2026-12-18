
package Sportsmeet;

import java.io.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();

        List<User> users = dao.getAllUsers();

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Sports Meet Users</title>");

        out.println("<style>");
        out.println("body{font-family:Arial;background:#eaf2f8;}");
        out.println(".box{width:650px;margin:40px auto;background:white;");
        out.println("padding:20px;border-radius:10px;}");
        out.println("table{width:100%;border-collapse:collapse;}");
        out.println("td,th{border:1px solid gray;padding:10px;}");
        out.println("th{background:#1769aa;color:white;}");
        out.println("</style></head><body>");

        out.println("<div class='box'>");

        out.println("<h2>Welcome to Sports Meet!</h2>");

        out.println("<h3>Hello, " + username + "</h3>");

        out.println("<h3>Registered Users</h3>");

        out.println("<table>");

        out.println("<tr><th>ID</th><th>Username</th><th>Email</th></tr>");

        for (User u : users) {

            out.println("<tr>");

            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getUsername() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='LogoutServlet'>Logout</a>");

        out.println("<hr>");

       

        out.println("</div></body></html>");
    }
}
