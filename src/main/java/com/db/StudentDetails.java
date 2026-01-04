package com.db;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.HashMap;

@WebServlet("/StudentDetails")
public class StudentDetails extends HttpServlet {
	Map<Integer,Student> stdmap = new HashMap<Integer,Student>();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String branch= request.getParameter("branch");

        PrintWriter out = response.getWriter();
       // Map<Integer,Student> stdmap = new HashMap<Integer,Student>();
        Student std= new Student(id,name,email,branch);
        stdmap.put(id,std);
        //out.print("id : " + id);
        //out.print(" name : " + name);
        out.println("Data added successfully.....");
        out.println(id);
        out.println(name);
        out.println(email);
        out.println(branch);
        
    }
    		@Override
    		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    			// TODO Auto-generated method stub
    			int id = Integer.parseInt(req.getParameter("id"));
    		    Student std=stdmap.get(id);
    		    PrintWriter out = resp.getWriter();
    		    if (std == null) {
    		        out.println("Student not found for id: " + id);
    		        return;
    		    }
    		  // std.getId();
    		  // std.getName();
    		  // std.getEmail();
    		 //  std.getBranch();
    		   out.print(std.getId());
    		  out.print(std.getName());
    		   out.print(std.getEmail());
    		   out.print(std.getBranch());
    		   
    		}
}
