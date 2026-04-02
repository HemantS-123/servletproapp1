//using GenericServlet program
package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;
import java.rmi.ServerException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public  class FirstServlet extends GenericServlet{
	
	public void init() {
		System.out.println("Servlet Initialized");
	}
	@Override
	public void service(ServletRequest req,ServletResponse res) throws ServerException,IOException{
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		String user_name=req.getParameter("uname");
		String user_email=req.getParameter("umail");
		System.out.println("<--------Data from HTML---------->");
		System.out.println("Username : "+user_name);
		System.out.println("User e-mail : "+user_email);
	}
	@Override
	public void destroy() {
		System.out.println("Servlet Destroy");
	}
}