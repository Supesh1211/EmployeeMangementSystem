package star;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class gold extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.sendRedirect("index.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        System.out.println("doPost() method reached");

        String a = req.getParameter("t1"); // name
        String b = req.getParameter("t2"); // email
        String c = req.getParameter("t3"); // password
        String d = req.getParameter("t4"); // confirm password
        String e = req.getParameter("t5"); // address

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection cn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/CravitaIndia",
                    "root",
                    "Sipcon@123"
            );

            PreparedStatement ps = cn.prepareStatement(
                "INSERT INTO employee (ename, eemail, epass, ecpass, eaddress) VALUES (?, ?, ?, ?, ?)"
            );

            ps.setString(1, a);
            ps.setString(2, b);
            ps.setString(3, c);
            ps.setString(4, d);
            ps.setString(5, e);

            ps.executeUpdate();

            System.out.println("Records saved");

            ps.close();
            cn.close();

            res.sendRedirect("success.html");

        } catch (Exception ex) {
            ex.printStackTrace(); // log actual error
        }
    }
}
