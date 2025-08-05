import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;

@WebServlet("/api/history")
public class CalculatorServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/calculator_db";
    private static final String DB_USER = "admin"; 
    private static final String DB_PASSWORD = ""; 

    // Handles GET request to fetch calculation history
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<String> historyList = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String sql = "SELECT expression FROM history ORDER BY id DESC";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                historyList.add(rs.getString("expression"));
            }
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();
        out.print(new Gson().toJson(historyList));
        out.flush();
    }

    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String expression = req.getParameter("expression");

        if (expression != null && !expression.isEmpty()) {
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String sql = "INSERT INTO history (expression) VALUES (?)";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, expression);
                pstmt.executeUpdate();
            } catch (SQLException e) {
                throw new ServletException("Database error", e);
            }
        }
        resp.setStatus(HttpServletResponse.SC_OK);
    }
    
    
    @Override
    public void init() throws ServletException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
             throw new ServletException("MySQL JDBC Driver not found", e);
        }
    }
}