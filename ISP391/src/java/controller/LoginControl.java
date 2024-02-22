/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

<<<<<<< HEAD

import dao.DAOUser;
import dao.DAODebt;
import entity.Dept;
=======
import dao.DAODebt;
import dao.DAOUser;
import entity.Debt;
>>>>>>> Create_Debt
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
import until.HashPass;

/**
 *
 * @author PC
 */
@WebServlet(name = "LoginControl", urlPatterns = {"/login"})
public class LoginControl extends HttpServlet {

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
        String username = request.getParameter("user");
        String password = request.getParameter("pass");
        String userEnteredCaptcha = request.getParameter("userEnteredCaptcha");
        HttpSession mySession = request.getSession();
        String actualCaptcha = (String) mySession.getAttribute("captcha");
        DAOUser dao = new DAOUser();
        Users a = dao.login(username, HashPass.toSHA1(password));

        if (userEnteredCaptcha.equals(actualCaptcha)) {
            if (a == null) {
                request.setAttribute("mess1", "Wrong username or password!!!");
                request.getRequestDispatcher("Login.jsp").forward(request, response);
            } else {
                // get total page
                DAODebt daoDebt = new DAODebt();
                int count = daoDebt.totalDebt(a.getUid());
                int endPage = count / 3;
                if (count % 3 != 0) {
                    endPage++;
                }
                HttpSession session = request.getSession();
                session.setAttribute("user", a);
<<<<<<< HEAD
                ArrayList<Dept> list = daoDebt.pagingDebt(1,a.getUid());
=======
                ArrayList<Debt> list = daoDebt.pagingDebt(1,a.getUid());
>>>>>>> Create_Debt
                request.setAttribute("index", 1);
                request.setAttribute("endPage", endPage);
                request.setAttribute("count", count);
                request.setAttribute("list", list);
                request.getRequestDispatcher("Home.jsp").forward(request, response);
            }
        } else {
            // Captcha is incorrect, show an error message and generate a new captcha

            request.setAttribute("mess1", "Incorrect Captcha. Please try again.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("Login.jsp");
            dispatcher.forward(request, response);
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
