package MyPackage;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@SuppressWarnings("serial")
public class AddToCartServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        MedicineStore store = new MedicineStore();
        ShoppingCart cart = new ShoppingCart();
        Medicine medicine = store.getMedicine(name);

        if (medicine != null) {
            cart.addItem(medicine, quantity);
            resp.sendRedirect("viewMedicines.jsp");
        } else {
            resp.getWriter().println("Medicine not found.");
        }
    }
}
