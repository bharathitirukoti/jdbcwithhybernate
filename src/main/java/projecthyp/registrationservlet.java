package projecthyp;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class registrationservlet extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String pinnumber = req.getParameter("pinnumber");
	String name =  req.getParameter("name");
	String email = req.getParameter("email");
	String password = req.getParameter("password");
	
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://lcalhost:3306/crud","root","root");
		String  sql="Insert into register(pinumber,email,password,name)values(?,?,?,?)";
		PreparedStatement pmst=conn.prepareStatement(sql);
		pmst.setString(1, pinnumber);
		pmst.setString(2, name);
		pmst.setString(3, email);
		pmst.setString(4, password);
		int i=pmst.executeUpdate();
		if(i>0) {
			resp.sendRedirect("welcome.jsp");
			
			}
		else {
			resp.sendRedirect("register.jsp");
		}
		pmst.close();
		conn.close();
		
		
	} catch (Exception e) {
		e.printStackTrace();
	}
		
	}
}

