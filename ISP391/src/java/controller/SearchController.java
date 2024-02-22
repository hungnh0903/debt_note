/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DAODebt;
<<<<<<< HEAD
import entity.Dept;
=======
import entity.Debt;
>>>>>>> Create_Debt
import entity.Users;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;

/**
 *
 * @author Admin
 */
@WebServlet(name = "SearchController", urlPatterns = {"/search"})
public class SearchController extends HttpServlet {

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
        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        if (user != null) {
            int userID = user.getUid();
            DAODebt dao = new DAODebt();

            String keywordString = request.getParameter("keyword") == null ? "" : request.getParameter("keyword");

            // get total page
            DAODebt daoDebt = new DAODebt();
<<<<<<< HEAD
            int count = daoDebt.totalDebtSearch(user.getUid(), keywordString);
=======
            int count = dao.totalDebtSearch(user.getUid(), keywordString);
>>>>>>> Create_Debt
            int endPage = count / 3;
            if (count % 3 != 0) {
                endPage++;
            }

            session.setAttribute("user", user);
            request.setAttribute("index", 1);
            request.setAttribute("endPage", endPage);
            request.setAttribute("count", count);

<<<<<<< HEAD
            ArrayList<Dept> list = dao.search(1,userID, keywordString);
=======
            ArrayList<Debt> list = dao.search(1,userID, keywordString);
>>>>>>> Create_Debt
            request.setAttribute("list", list);
            request.setAttribute("keyword", keywordString);

            request.getRequestDispatcher("Home.jsp").forward(request, response);
        }

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);

    }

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
