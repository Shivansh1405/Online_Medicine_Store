package MyPackage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addMedicine")
public class AddMedicineServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get form data
        String name = request.getParameter("name");
        String priceStr = request.getParameter("price");
        String description = request.getParameter("description");
        String expiryDate = request.getParameter("expiryDate");
        String stockStr = request.getParameter("stock");

        try {
            double price = Double.parseDouble(priceStr);
            int stock = Integer.parseInt(stockStr);

            // Insert into database
            try (Connection conn = Database.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                         "INSERT INTO medicines (name, price, description, expirydate, stock) VALUES (?, ?, ?, ?, ?)")) {

                stmt.setString(1, name);
                stmt.setDouble(2, price);
                stmt.setString(3, description);
                stmt.setString(4, expiryDate);
                stmt.setInt(5, stock);
                stmt.executeUpdate();

                response.setContentType("text/html");
                response.getWriter().println("✅ Medicine added successfully.<a href='addToMedicine.jsp'>Add another</a>");
                response.setContentType("text/html");
                response.getWriter().println("Medicine Table. <a href='viewMedicine.jsp'>Availabe Stock</a>");
            } catch (SQLException e) {
                response.getWriter().println("❌ SQL Error: " + e.getMessage());
            }
        } catch (NumberFormatException e) {
            response.getWriter().println("❌ Invalid number format: " + e.getMessage());
        }
    }
}
