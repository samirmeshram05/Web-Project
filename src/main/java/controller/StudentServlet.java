package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import services.StdService;

import java.io.IOException;

import entity.Student;
import factory.ServiceFactory;

@WebServlet("/add")
public class StudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		Student std = new Student();
		StdService service = ServiceFactory.getService();
		String lable = request.getParameter("button");

		if (lable.equals("insert")) {

			std.setId(Integer.parseInt(request.getParameter("id")));
			std.setName(request.getParameter("name"));
			std.setEmail(request.getParameter("email"));
			std.setCourse(request.getParameter("course"));
			std.setTime(request.getParameter("time"));

			String st = service.addStudent(std);

			RequestDispatcher rs = request.getRequestDispatcher("/success.html");
			rs.forward(request, response);

		}

	}
}
