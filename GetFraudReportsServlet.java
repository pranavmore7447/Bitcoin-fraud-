import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//@WebServlet("/getFraudReports")
public class GetFraudReportsServlet extends HttpServlet {


    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            	Class.forName("org.postgresql.Driver");
		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/bitcoinfraud","postgres","");
            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM fraud_reports ORDER BY report_date DESC");

            StringBuilder html = new StringBuilder();
            boolean hasData = false;

            while (rs.next()) {
                hasData = true;

                html.append("<tr>");
                html.append("<td>").append(rs.getInt("id")).append("</td>");
                html.append("<td>").append(rs.getString("fraud_type")).append("</td>");
                html.append("<td>").append(rs.getString("description")).append("</td>");
                html.append("<td>").append(rs.getString("btc_address")).append("</td>");
                html.append("<td>").append(rs.getString("name")).append("</td>");
            //  html.append("<td>").append(rs.getString("email")).append("</td>");
                html.append("<td>").append(rs.getString("status")).append("</td>");
                html.append("<td>").append(rs.getTimestamp("report_date")).append("</td>");
           /*   html.append("<td>");
                html.append("<button class='pendingBtn'>Pending</button>");
                html.append("<button class='investBtn'>Investigate</button>");
                html.append("<button class='resolveBtn'>Resolve</button>");
                html.append("</td>");
	   */
                html.append("</tr>");
            }

            if (!hasData) {
                html.append("<tr><td colspan='8'>No reports found</td></tr>");
            }

            out.print(html.toString());

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.print("<tr><td colspan='8'>Database Error</td></tr>");
        }
    }
}
