/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DAOAdmin;
import entity.Users;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.Vector;

/**
 *
 * @author PC
 */
@WebServlet(name = "AdminControl", urlPatterns = {"/admin"})
public class AdminControl extends HttpServlet {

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
        DAOAdmin dao = new DAOAdmin();
        String keyword = request.getParameter("search");
        String indexStr = request.getParameter("index");
        Vector<Users> str = null;
        int index, count;
        if (indexStr == null) {
            index = 1;
        } else {
            index = Integer.parseInt(indexStr);
        }
        if (keyword != null && !keyword.isEmpty()) {
            count = dao.totalUser(keyword);
            str = dao.searchUser(keyword, index);
        } else {
            count = dao.totalUser("");
            str = dao.searchUser("", index);
        }
        int endPage = count / 10;
        if (count % 10 != 0) {
            endPage++;
        }
        HttpSession session = request.getSession();
        session.setAttribute("info", str);
        request.setAttribute("show", str);
        request.setAttribute("count", count);
        request.setAttribute("keyword", keyword);
        request.setAttribute("index", index);
        request.setAttribute("endPage", endPage);
        Users userList = (Users) session.getAttribute("user");
        int isAdmin = userList.getIsAdmin();
        int isDelete = userList.getIsDelete();
        if (isAdmin == 1 && isDelete == 0) {
            request.getRequestDispatcher("AdminControl.jsp").forward(request, response);
        } else if (isDelete == 1) {
            request.getRequestDispatcher("ErrorPage.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("ErrorPage.jsp").forward(request, response);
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
