package MyPackage;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

@SuppressWarnings("serial")
public class ViewCartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ShoppingCart cart = new ShoppingCart();
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<h2>Your Cart</h2>");
        cart.displayCart(); // Outputs directly to console, modify if you want full JSP version
        out.println("<a href='viewMedicine.jsp'>Back to Store</a>");
        out.println("</body></html>");
    }
}
