/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DaoDebt;
import entity.Debtors;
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
            DaoDebt dao = new DaoDebt();
            String message = "";
            String keywordString = request.getParameter("keyword") == null ? "" : request.getParameter("keyword");
            String searchType = request.getParameter("searchType");

            ArrayList<Debtors> list = new ArrayList<>();
            int count = 0;

            if ("name".equals(searchType)) {
                count = dao.totalDebtSearchByName(userID, keywordString);
                list = dao.searchByName(1, userID, keywordString);
            } else if ("amount".equals(searchType)) {
                double min = Double.parseDouble(request.getParameter("min"));
                double max = Double.parseDouble(request.getParameter("max"));
                if (min < 0 || max < min) {
                    message = "Please check your input again";
                } else {
                    count = dao.totalDebtSearchByAmount(userID, min, max);
                    list = dao.searchByAmount(1, userID, min, max);
                }
                count = dao.totalDebtSearchByAmount(userID, min, max);
                list = dao.searchByAmount(1, userID, min, max);
            }
            request.setAttribute("list", list);
            request.setAttribute("count", count);
            request.setAttribute("searchType", searchType);
            request.setAttribute("keyword", keywordString);
            request.setAttribute("min", request.getParameter("min"));
            request.setAttribute("max", request.getParameter("max"));
            request.setAttribute("mess1", message);
            request.getRequestDispatcher("HomeControl?index=1").forward(request, response);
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
