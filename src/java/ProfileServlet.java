import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ProfileBean;

public class ProfileServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if ("update".equals(action)) {
            String studentID = request.getParameter("studentId");
            String name = request.getParameter("name");
            String programme = request.getParameter("programme");
            String email = request.getParameter("email");
            String hobbies = request.getParameter("hobbies");
            String introduction = request.getParameter("intro");

            try {
                Connection conn = DriverManager.getConnection(
                        "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
                String query = "UPDATE Profile SET name = ?, programme = ?, email = ?, "
                             + "hobbies = ?, introduction = ? WHERE studentID = ?";
                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setString(1, name);
                stmt.setString(2, programme);
                stmt.setString(3, email);
                stmt.setString(4, hobbies);
                stmt.setString(5, introduction);
                stmt.setString(6, studentID);
                stmt.executeUpdate();
                stmt.close();
                conn.close();

                response.sendRedirect("ProfileServlet?action=view");
            } catch (SQLException e) {
                e.printStackTrace();
                PrintWriter out = response.getWriter();
                out.println("<p>Error updating profile: " + e.getMessage() + "</p>");
            }
        } else if ("edit".equals(action)) {
            String studentID = request.getParameter("studentID");
            ProfileBean profile = null;

            try {
                Connection conn = DriverManager.getConnection(
                        "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
                String query = "SELECT * FROM Profile WHERE studentID = ?";
                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setString(1, studentID);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    profile = new ProfileBean(
                            rs.getString("studentID"),
                            rs.getString("name"),
                            rs.getString("programme"),
                            rs.getString("email"),
                            rs.getString("hobbies"),
                            rs.getString("introduction")
                    );
                }

                rs.close();
                stmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }

            request.setAttribute("profile", profile);
            RequestDispatcher dispatcher = request.getRequestDispatcher("editProfile.jsp");
            dispatcher.forward(request, response);
        } else if ("delete".equals(action)) {
            String studentID = request.getParameter("studentID");

            try {
                Connection conn = DriverManager.getConnection(
                        "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
                String query = "DELETE FROM Profile WHERE studentID = ?";
                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setString(1, studentID);
                stmt.executeUpdate();
                stmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }

            response.sendRedirect("ProfileServlet?action=view");
        } else if ("search".equals(action)) {
            String keyword = request.getParameter("keyword");
            List<ProfileBean> profiles = new ArrayList<>();

            try {
                Connection conn = DriverManager.getConnection(
                        "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
                String query = "SELECT * FROM Profile WHERE LOWER(studentID) LIKE ? OR LOWER(name) LIKE ?";
                PreparedStatement stmt = conn.prepareStatement(query);
                String pattern = "%" + (keyword == null ? "" : keyword.trim().toLowerCase()) + "%";
                stmt.setString(1, pattern);
                stmt.setString(2, pattern);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    ProfileBean p = new ProfileBean(
                            rs.getString("studentID"),
                            rs.getString("name"),
                            rs.getString("programme"),
                            rs.getString("email"),
                            rs.getString("hobbies"),
                            rs.getString("introduction")
                    );
                    profiles.add(p);
                }

                rs.close();
                stmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }

            request.setAttribute("profiles", profiles);
            request.setAttribute("keyword", keyword);
            RequestDispatcher dispatcher = request.getRequestDispatcher("viewProfiles.jsp");
            dispatcher.forward(request, response);
        } else if ("view".equals(action) || "GET".equalsIgnoreCase(request.getMethod())) {
            List<ProfileBean> profiles = new ArrayList<>();

            try {
                Connection conn = DriverManager.getConnection(
                        "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
                String query = "SELECT * FROM Profile";
                PreparedStatement stmt = conn.prepareStatement(query);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    ProfileBean p = new ProfileBean(
                            rs.getString("studentID"),
                            rs.getString("name"),
                            rs.getString("programme"),
                            rs.getString("email"),
                            rs.getString("hobbies"),
                            rs.getString("introduction")
                    );
                    profiles.add(p);
                }

                rs.close();
                stmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }

            request.setAttribute("profiles", profiles);
            RequestDispatcher dispatcher = request.getRequestDispatcher("viewProfiles.jsp");
            dispatcher.forward(request, response);
        } else {
            String studentID = request.getParameter("studentId");
            String name = request.getParameter("name");
            String programme = request.getParameter("programme");
            String email = request.getParameter("email");
            String hobbies = request.getParameter("hobbies");
            String introduction = request.getParameter("intro");

            ProfileBean profile = new ProfileBean(studentID, name, programme, email, hobbies, introduction);

            try {
                Connection conn = DriverManager.getConnection(
                        "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
                String query = "INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setString(1, profile.getStudentID());
                stmt.setString(2, profile.getName());
                stmt.setString(3, profile.getProgramme());
                stmt.setString(4, profile.getEmail());
                stmt.setString(5, profile.getHobbies());
                stmt.setString(6, profile.getIntroduction());
                stmt.executeUpdate();
                stmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }

            request.setAttribute("profile", profile);
            RequestDispatcher dispatcher = request.getRequestDispatcher("profile.jsp");
            dispatcher.forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
