package star;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet{
	
	public void doPost(HttpServletRequest req,HttpServletResponse res)
	{
		String a,b;
		
		a=req.getParameter("t1");   //email
		b=req.getParameter("t2");   //password
		//System.out.println(a);
		
		try
		{
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/CravitaIndia",
                    "root",
                    "Sipcon@123");
			PreparedStatement ps=cn.prepareStatement("SELECT * FROM employee WHERE eemail ='"+a+"' and epass='"+b+"'");
		ResultSet rs =ps.executeQuery();
		if(rs.next())
		{
			//System.out.println("Login successfull");
			//res.getWriter().println("Login Succesfull ");
			
			          //html code
			
			res.getWriter().println("<html>");
			res.getWriter().println("<body>");
			res.getWriter().println("<h1>Login Successfull </h1>"+a); //Dynamic Web Content


			res.getWriter().println("</body>");
			res.getWriter().println("</html>");
		}
		else
		{
			//res.getWriter().println("Login Faild !");
			//System.out.println("Login Faild");
			
			res.getWriter().println("<html>");
			res.getWriter().println("<body>");
			res.getWriter().println("<h1>Login Faild </h1> ");


			res.getWriter().println("</body>");
			res.getWriter().println("</html>");
			
			
			
		}
		}
		
		
		
		catch(Exception ex)
		{
			
		}
	}

}
