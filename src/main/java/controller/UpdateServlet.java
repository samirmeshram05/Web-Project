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

@WebServlet("/update")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    StdService service = ServiceFactory.getService();

	    // ✅ get id from URL
	    int id = Integer.parseInt(request.getParameter("id"));

	    System.out.println("Searching ID: " + id);

	    // ✅ call DAO/service
	    Student search = service.searchStudent(id);

	    // ✅ ADD NULL CHECK HERE
	    if (search != null) {

	        request.setAttribute("student", search);

	        request.getRequestDispatcher("/edit.jsp").forward(request, response);

	        /*RequestDispatcher rs = request.getRequestDispatcher("/edit.jsp");
	        rs.forward(request, response);*/

	    } else {

	        System.out.println("Record not found!");

	        // redirect if no data
	        response.sendRedirect("display");

	        // OR you can show message page
	        // request.setAttribute("msg", "Record not found");
	        // request.getRequestDispatcher("/error.jsp").forward(request, response);
	    }
	}

	// ================= GET (Load data into edit form) =================
	/* protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		StdService service = ServiceFactory.getService();

		// ✅ get id from URL: update?id=101
		int id = Integer.parseInt(request.getParameter("id"));

		Student search = service.searchStudent(id);

		if (search != null) {
			request.setAttribute("student", search);
			RequestDispatcher rs = request.getRequestDispatcher("/edit.jsp");
			rs.forward(request, response);
		} else {
			response.sendRedirect("index.html");
		}
	}*/

	// ================= POST (Update data) =================
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		StdService service = ServiceFactory.getService();
		Student std = new Student();

		//std.setId(Integer.parseInt(request.getParameter("id")));
		std.setId(Integer.parseInt(request.getParameter("id")));
		std.setName(request.getParameter("name"));
		std.setEmail(request.getParameter("email"));
		std.setCourse(request.getParameter("course"));
		std.setTime(request.getParameter("time"));

		String result = service.updateStudent(std);

		if ("success".equals(result)) {

			ArrayList<Student> data = service.getdata();

			request.setAttribute("student", data);

			RequestDispatcher rs = request.getRequestDispatcher("/display.jsp");
			rs.forward(request, response);
		} else {
			response.sendRedirect("index.html");
		}
		System.out.println("ID: " + request.getParameter("id"));
		System.out.println("Name: " + request.getParameter("name"));
		System.out.println("Update called!");
	}
}

/*
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

      Student std = new Student();
		
		StdService service = ServiceFactory.getService();
		
		String lable = request.getParameter("button");
		
		if(lable.equals("update")) {
			
			
			System.out.println("i m in search");
			
			ArrayList<Student> getdata = service.getdata();
			
			String path = request.getPathInfo(); // /dis/101
			
			int id = Integer.parseInt(path.substring(1));
			
			Student search = service.searchStudent(id);
			
			if(search !=null) {
				
				request.setAttribute("student",search);
				RequestDispatcher rs = request.getRequestDispatcher("/edit.html");
			rs.forward(request, response);
			}
			else {
				RequestDispatcher rs = request.getRequestDispatcher("/index.html");
				rs.forward(request, response);
			}
		}
		
		
	
	
	
	}*/

	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	/*protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
		Student std = new Student();
        StdService service = ServiceFactory.getService();

        String lable = request.getParameter("button");

        if ("update".equals(lable)) {

            std.setId(Integer.parseInt(request.getParameter("id")));
            std.setName(request.getParameter("name"));
            std.setEmail(request.getParameter("email"));
            std.setCourse(request.getParameter("course"));
            std.setTime(request.getParameter("time"));

            String st = service.updateStudent(std);
            
            if("success".equals(st)) {
            
            ArrayList<Student> data = service.getdata();
            	
            request.setAttribute("student", st);
            
            RequestDispatcher rs = request.getRequestDispatcher("/display.jsp");
            rs.forward(request, response);
            }
        }
            
	}

}*/
