package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class HelloServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head><title>AWS Deployment</title></head>");
        out.println("<body style='font-family: Arial, sans-serif; text-align: center; margin-top: 50px;'>");
        out.println("<h1 style='color: #2c3e50;'>Hello from your AWS EC2 Instance!</h1>");
        out.println("<p style='color: #7f8c8d; font-size: 18px;'>Your WAR file has been deployed successfully using Apache Tomcat.</p>");
        out.println("</body></html>");
    }
}