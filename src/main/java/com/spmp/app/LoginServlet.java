package com.spmp.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;



/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String WELCOME_PAGE = "welcome";
	private static final String ERROR_MESSAGE = "Invalid Username or Password";

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public LoginServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(request.getContextPath());

		response.setContentType("text/html;charset=UTF=8");
		PrintWriter out = response.getWriter();

		out.println("<!DOCTYPE html>");
		out.println("<html>");
		out.println("<head>");
		out.println("<title>SPMP Politeknik Mukah Sarawak");
		out.println("</title>");
		out.println("<h1>Selamat Datang</h1>");
		out.println("</head>");
	
		out.println("<body>");
		
		//error
		String error = (String) request.getAttribute("error");
		if (error !=null) {
			out.println("<p style = 'color:red;'>" + error +"</p>");
		}
		
		out.println("<form action ='login' method='post'>");
		out.println("<table>");
		out.println("<td>No.KP:</td>");
		out.println("<td><input name = 'kadpengenalan' type='text' required></td>");
		out.println("<tr>");
		out.println("<td>Kata Laluan / No. Pend:</td> ");
		out.println("<td><input name = 'pendaftaran' type='password' required></td>");
		out.println("</tr>");
		out.println("<td><input type = 'submit' value = 'Submit'></td>");
		out.println("</table>");
		out.println("</form>");
		out.println("</body>");
		out.println("</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		// doGet(request, response);
		String kadpengString = request.getParameter("kadpengenalan");
		String pendString = request.getParameter("pendaftaran");

		String validkadpengString = "goober";
		String validpendString = "pass";

		if (kadpengString.equals(validkadpengString) && pendString.equals(validpendString)) {
			HttpSession session = request.getSession();
			session.setAttribute("namaPengguna",validkadpengString);
			response.sendRedirect(WELCOME_PAGE);
		} else {
			request.setAttribute("error", ERROR_MESSAGE);
			doGet(request, response);
			

		}
	
	}

}
