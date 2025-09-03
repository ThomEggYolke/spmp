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
 * Servlet implementation class WelcomeServlet
 */
@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public WelcomeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		HttpSession session = request.getSession(false);
		if((session == null) || session.getAttribute("namaPengguna")==null){
			response.sendRedirect("error.html");
		}
		
		String kadpengString = (String)session.getAttribute("namaPengguna");
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.println("<!DOCTYPE html>");
		out.println("<html>");
		out.println("<head>");
		out.println("<title>SPMP Politeknik Mukah Sarawak");
		out.println("</title>");
		out.println("<h1>Selamat Datang:: VICTOR PARAN WILLIE</h1>");
		out.println("</head>");
		out.println("<body>");
		out.println("<p>Tarikh Akhir Login Pada:</p>");
		
		out.println("<table>");
		
		out.println("<tr>");
		out.println("<th><img src = http://spmp.pmu.edu.my/utama_files/hhp.png></th>");
		out.println("<th><img src = http://spmp.pmu.edu.my/utama_files/daftar.png></th>");
		out.println("<th><img src = http://spmp.pmu.edu.my/utama_files/upli.png></th>");
		out.println("<th><img src = http://spmp.pmu.edu.my/utama_files/kamsis.png></th>");
		out.println("</tr>");
		
		out.println("<tr>");
		out.println("<td align ='center'><a href = 'http://spmp.pmu.edu.my/uspmp2/menustafhep.jsp'>Hal Ehwal Pelajar</td>");
		out.println("<td align ='center'><a href ='http://spmp.pmu.edu.my/udaftar/logindaftarverify.jsp'>Daftar Kursus</td>");
		out.println("<td align ='center'><a href ='http://spmp.pmu.edu.my/upliv2/loginverifikasi.jsp'>Latihan Industri</td>");
		out.println("<td align ='center'><a href ='http://spmp.pmu.edu.my/ukamsisv2/loginverifikasikamsis.jsp'>Pengurusan Asrama</td>");
		out.println("</tr>");
		
		out.println("<tr>");
		out.println("<th><img src = http://spmp.pmu.edu.my/utama_files/exam.png></th>");
		out.println("<th><img src = http://spmp.pmu.edu.my/utama_files/koko.png></th>");
		out.println("<th><img src = http://spmp.pmu.edu.my/utama_files/kaunselor.png></th>");
		out.println("<th><img src = http://spmp.pmu.edu.my/utama_files/ipad.png></th>");
		out.println("</tr>");
		
		out.println("<tr>");
		out.println("<td align ='center'><a href ='http://spmp.pmu.edu.my/uexam2/loginverifyexam.jsp'>Peperiksaan</td>");
		out.println("<td align ='center'><a href ='http://spmp.pmu.edu.my/ukoko2/uservalidate.jsp'>Ko Kurikulum</td>");
		out.println("<td align ='center'><a href ='http://spmp.pmu.edu.my/ukaunselor2/loginverifikasikaunseling.jsp'>Kaunseling</td>");
		out.println("<td align ='center'><a href ='http://spmp.pmu.edu.my/upakademik/loginpaverify.jsp'>Penasihat Akademik</td>");
		out.println("</tr>");
		
		out.println("<tr>");
		out.println("<th><img src = http://spmp.pmu.edu.my/utama_files/esolms.png></th>");
		out.println("</tr>");
		
		out.println("<tr>");
		out.println("<td align ='center'><a href ='http://spmp.pmu.edu.my/usolms/loginverifyisolms.jsp'>iSOLMS</td>");
		out.println("</tr>");
		
		out.println("<a href='logout'>Logout</a>");

		
		out.println("</body>");
		out.println("</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
