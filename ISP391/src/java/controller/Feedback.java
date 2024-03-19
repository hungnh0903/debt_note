/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DAOAdmin;
import entity.Users;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;

/**
 *
 * @author PC
 */
@WebServlet(name = "Feedback", urlPatterns = {"/Feedback"})
public class Feedback extends HttpServlet {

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
        String service = request.getParameter("service");
        HttpSession session = request.getSession();
        DAOAdmin dao = new DAOAdmin();
        Users user = (Users) session.getAttribute("user");
        if (service.equals("sendfeedback")) {
            String fb = request.getParameter("feedtext");
            if (fb.isEmpty() || fb == null) {
                request.setAttribute("mess2", "Please enter your feedback before submit !!!");
                RequestDispatcher dispatcher = request.getRequestDispatcher("Feedback.jsp");
                dispatcher.forward(request, response);
            } else {
                dao.sendFeedback(fb, user.getUid());
                request.setAttribute("mess", "Feedback sent successfully !!!");
                RequestDispatcher dispatcher = request.getRequestDispatcher("Feedback.jsp");
                dispatcher.forward(request, response);
            }
        }

        if (service.equals("viewfeedback")) {
            String indexStr = request.getParameter("index");

            int index = 1;
            if (indexStr == null) {
                index = 1;
            } else {
                index = Integer.parseInt(indexStr);
            }

            int count = dao.totalFeedback();
            int endPage = count / 10;
            if (count % 10 != 0) {
                endPage++;
            }

            ArrayList<entity.Feedback> list = dao.viewFeedback(index);
            request.setAttribute("index", index);
            request.setAttribute("count", count);
            request.setAttribute("endPage", endPage);
            request.setAttribute("list", list);
            Users userList = (Users) session.getAttribute("user");
            int isAdmin = userList.getIsAdmin();
            int isDelete = userList.getIsDelete();
            if (isAdmin == 1 && isDelete == 0) {
                request.getRequestDispatcher("viewfeedback.jsp").forward(request, response);
            } else if (isDelete == 1) {
                request.getRequestDispatcher("Login.jsp").forward(request, response);
            } else {
                request.getRequestDispatcher("Home.jsp").forward(request, response);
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
