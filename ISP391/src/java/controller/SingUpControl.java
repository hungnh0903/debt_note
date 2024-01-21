/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DaoSignUp;
import entity.Users;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Timestamp;
import until.HashPass;

/**
 *
 * @author QUYNH TRANG
 */
@WebServlet(name = "SingUpControl", urlPatterns = {"/SignUp"})
public class SingUpControl extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            DaoSignUp daoSign = new DaoSignUp();
            String service = request.getParameter("service");
            if (service.equals("signup")) {
                String submit = request.getParameter("submit");
                String st = "";
                if (submit == null) {
                    response.sendRedirect("/SignUp.jsp");
                } else {
                    String fullName = request.getParameter("fullName");
                    String userName = request.getParameter("userName");
                    String password = request.getParameter("pass");
                    String address = request.getParameter("address");
                    String phone = request.getParameter("phone");
                    String email = request.getParameter("email");
                    Users user = daoSign.getUserName(userName);
                    String hashedPassword = HashPass.toSHA1(password);
                    int isAdmin = 0;
                    Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
                    if (user == null) {
                        int n = daoSign.insertUsers(new Users(0, fullName, userName, hashedPassword, address, phone,
                                email, isAdmin, currentTimestamp, null, userName, 0, null, " "));
//                    System.out.println("Successful");
                        request.setAttribute("mess1", "Register successful");
                        RequestDispatcher dispath = request.getRequestDispatcher("/Login.jsp");
                        // run
                        dispath.forward(request, response);
                    } else {
                        st = "Unsuccessful! Sign up again please";
                        request.setAttribute("mess1", st);
                        response.sendRedirect("/SignUp.jsp");
                    }
                }
            }
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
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
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
