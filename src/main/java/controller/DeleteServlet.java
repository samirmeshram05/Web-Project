package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import services.StdService;
import factory.ServiceFactory;

import java.io.IOException;

@SuppressWarnings("serial")
@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        StdService service = ServiceFactory.getService();

        // ✅ get ID from URL
        int id = Integer.parseInt(request.getParameter("id"));

        System.out.println("Deleting ID: " + id);

        String result = service.deleteStudent(id);

        if ("success".equals(result)) {
            // ✅ redirect after delete
            response.sendRedirect("display.html");
        } else {
            response.sendRedirect("index.html");
        }
    }
}