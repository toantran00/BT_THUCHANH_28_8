package vn.iotstar.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class hello_1
 */
@WebServlet("/home")
public class hello_1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
  
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				//Bước 1:Nhận tham số request
				String name = req.getParameter("ten");
				//Bước 2:Xử lý tham số
				resp.setCharacterEncoding("UTF-8");
				//Bước 3:Phản hồi kết quả
				resp.setContentType("text/html");
				PrintWriter out = resp.getWriter();
				out.print("hello "+ name);
				out.close();
	}

}
