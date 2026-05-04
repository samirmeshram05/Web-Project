package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import services.StdService;

import java.io.IOException;
import java.util.ArrayList;

import entity.Student;
import factory.ServiceFactory;

@WebServlet("/display")
public class ServletDis extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/*protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		StdService service = ServiceFactory.getService();
		RequestDispatcher rs;

		String para = request.getParameter("display");

		// ✅ Safe null check
		if ("display".equals(para)) {

			ArrayList<Student> st = service.getdata();

			if (st != null) {

				request.setAttribute("student", st);
				rs = request.getRequestDispatcher("/display.jsp");
				rs.forward(request, response);

			} else {

				rs = request.getRequestDispatcher("/index.html");
				rs.forward(request, response);
			}

		} else {
			// ✅ Handle case when parameter is null or missing
			rs = request.getRequestDispatcher("/index.html");
			rs.forward(request, response);
		}
		
		String name = request.getParameter("name");

		ArrayList<Student> st;

		if (name != null && !name.isEmpty()) {
		    st = service.searchByName(name);   // 🔍 search
		} else {
		    st = service.getdata();            // normal
		}

		request.setAttribute("student", st);
		request.getRequestDispatcher("/display.jsp").forward(request, response);
	}*/
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    StdService service = ServiceFactory.getService();

	    String name = request.getParameter("name");

	    ArrayList<Student> st;

	    // 🔍 SEARCH OR NORMAL DATA
	    if (name != null && !name.isEmpty()) {
	        st = service.searchByName(name);
	    } else {
	        st = service.getdata();
	    }

	    // ✅ set data
	    request.setAttribute("student", st);

	    // ✅ ONLY ONE FORWARD
	    RequestDispatcher rs = request.getRequestDispatcher("/display.jsp");
	    rs.forward(request, response);
	}
}