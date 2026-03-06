import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.math.BigDecimal;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//@WebServlet("/SaveReportServlet")
public class SaveReportServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    response.getWriter().println("This URL only supports POST method.");
}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
	
	PrintWriter out=response.getWriter();
        String fraudType = request.getParameter("fraud_type");
        String description = request.getParameter("description");
        String btcAddress = request.getParameter("btc_address");
        String amountLost = request.getParameter("amount_lost");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
//Class.forName("org.postgresql.Driver");

  //          Connection con = DriverManager.getConnection("jdbc:postgresql:bitcoinfraud","postgres","");
	out.println("hello.");

        try {
	 out.println("hello2");

//    Connection con = DBConnection.getConnection();
 Class.forName("org.postgresql.Driver");
//Connection con = DriverManager.getConnection("jdbc:postgresql:bitcoinfraud","postgres","");
Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/bitcoinfraud","postgres","");
   //String query = "INSERT INTO reports (fraud_type, description, btc_address, amount_lost, name, email) VALUES (?, ?, ?, ?, ?, ?)";
	String query = "INSERT INTO fraud_reports (fraud_type, description, btc_address, amount_lost, name, email) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, fraudType);
            ps.setString(2, description);
            ps.setString(3, btcAddress);

            if (amountLost == null || amountLost.isEmpty()) {
                ps.setNull(4, java.sql.Types.NUMERIC);
            } else {
                ps.setBigDecimal(4, new BigDecimal(amountLost));
            }

            ps.setString(5, name);
            ps.setString(6, email);

            ps.executeUpdate();
                out.println("Fraud Type: " + fraudType);
		out.println("Description: " + description);
		out.println("BTC Address: " + btcAddress);
		out.println("Amount Lost: " + amountLost);
		out.println("Name: " + name);
		out.println("Email: " + email);

            response.sendRedirect("http://localhost:8080/examples/html/report.html");

            ps.close();
            con.close();

        } catch (Exception e) {
    	System.out.println(e);
}
    }
}
