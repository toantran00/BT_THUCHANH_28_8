package vn.iotstar.controllers;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(urlPatterns = {"/check-config"},
initParams = {
		@WebInitParam(name="name",value="Tran Van Cong Toan"),
		@WebInitParam(name = "email",value = "toandeptrai@gmail.com")
})
public class CheckConfigServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		ServletConfig sc = getServletConfig();
		String name = sc.getInitParameter("name");
		String email = sc.getInitParameter("email");
		resp.setCharacterEncoding("UTF-8");
		PrintWriter out = resp.getWriter();
		 out.println("<html><body>");
	        out.println("<h1>Servlet Configuration</h1>");
	        out.println("<p>Name: " + name + "</p>");
	        out.println("<p>Email: " + email + "</p>");
	        out.println("</body></html>");
	}

}
