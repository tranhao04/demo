/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controllerHE181274;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author hao23
 */
public class NumberHE181274 extends HttpServlet {
   
    /** 
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet NumbetHE181274</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet NumbetHE181274 at " + request.getContextPath () + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    } 

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /** 
     * Handles the HTTP <code>GET</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    } 

    /** 
     * Handles the HTTP <code>POST</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        //processRequest(request, response);
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String num1 = request.getParameter("num1");
        String num2 = request.getParameter("num2");
        String num3 = request.getParameter("num3");
        String action = request.getParameter("option");
        if(num1.isEmpty()|| num2.isEmpty()||num3.isEmpty()) response.sendRedirect("number.html");
        double n1, n2, n3, rs = 0;
        try {
            n1 = Double.parseDouble(num1);
            n2 = Double.parseDouble(num2);
            n3 = Double.parseDouble(num3);
            switch (action) {
                case "1+2":
                    rs = n1 + n2;
                    out.println("<h1> Result: "+ rs +"</h1>");
                    break;
                case "2+3":
                    rs = n2 + n3;
                    out.println("<h1> Result: "+ rs +"</h1>");
                    break;
                case "3-1":
                    rs = n3 - n1;
                    out.println("<h1> Result: "+ rs +"</h1>");
                    break;
                case "3x2":
                    rs = n3*n2;
                    out.println("<h1> Result: "+ rs +"</h1>");
                    break;
                case "1:2":                   
                    if(n2 == 0) out.println("<h2>Cannot divide by zero</h2>");
                    else {
                        rs = n1/n2;
                        out.println("<h1> Result: "+ rs +"</h1>");
                    }
                    break;
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
        
    }

    /** 
     * Returns a short description of the servlet.
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
