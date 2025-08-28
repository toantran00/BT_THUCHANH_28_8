package vn.iotstar.controllers;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(urlPatterns = {"/createcookie"})
public class CreateCookie extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String ten =  req.getParameter("name");
		String ho_lot = req.getParameter("firstname");
		Cookie first_name = new Cookie("ten", ten);
		Cookie last_name = new Cookie("firstname", ho_lot);
		first_name.setMaxAge(60 * 60 * 24);
		last_name.setMaxAge(60 * 60 * 24);
		resp.addCookie(first_name);
		resp.addCookie(last_name);
		PrintWriter out = resp.getWriter();
		out.println("<b>First Name</b>: " + first_name.getValue() + " - <b>Last Name</b>: " +
				last_name.getValue());
	}
}
