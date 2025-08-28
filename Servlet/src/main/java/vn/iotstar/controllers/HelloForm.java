package vn.iotstar.controllers;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(urlPatterns = {"/helloform"})
public class HelloForm extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String ten = req.getParameter("ten");
		String holot = req.getParameter("holot");
		//Hiển thị dữ liệu
		PrintWriter out = resp.getWriter();
		out.print("<b>First name</b>:"+ten+"<br/><b>Last name</b>:"+holot);
		out.close();
		
	}
}
