package MyPackage;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

@SuppressWarnings("serial")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String role = req.getParameter("role");

        if ("supplier".equals(role)) {
            String username = req.getParameter("username");
            String password = req.getParameter("password");

            if ("supplier".equals(username) && "password123".equals(password)) {
                req.getRequestDispatcher("addToMedicine.jsp").forward(req, resp);
            } else {
                resp.setContentType("text/html");
                PrintWriter out = resp.getWriter();
                out.println("<h3>Invalid supplier credentials.</h3>");
                out.println("<a href='index.jsp'>Back to Login</a>");
            }
        } else if ("customer".equals(role)) {
            // No password check needed
            String customerName = req.getParameter("username");
            req.setAttribute("customerName", customerName); // optional
            req.getRequestDispatcher("viewMedicine.jsp").forward(req, resp);
        } else {
            resp.getWriter().println("Invalid role selected.");
        }
    }
}
