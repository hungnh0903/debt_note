/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DaoDebt;
import entity.Debtors;
import entity.Debt_Details;
import entity.Users;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

@WebServlet(name = "BillController", urlPatterns = {"/BillController"})
public class BillController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DaoDebt daoDebt = new DaoDebt();
        String service = request.getParameter("service");
        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        if (service.equals("createBill")) {
            String submit = request.getParameter("submit");
            if (submit == null) {
                // get total page
                int count = daoDebt.totalDebt(user.getUid());
                int endPage = count / 3;
                if (count % 3 != 0) {
                    endPage++;
                }
                String partnerName = request.getParameter("partnerName");
                int deptId = Integer.parseInt(request.getParameter("deptId"));
                ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());
                request.setAttribute("index", 1);
                request.setAttribute("list", list);
                request.setAttribute("endPage", endPage);
                request.setAttribute("count", count);
                request.setAttribute("partnerName", partnerName);
                request.setAttribute("deptId", deptId);
                RequestDispatcher dispath = request.getRequestDispatcher("Bill.jsp");
                dispath.forward(request, response);

            } else {
                    int count = daoDebt.totalDebt(user.getUid());
                    int endPage = (count / 3) + ((count % 3 != 0) ? 1 : 0);

                    String description = request.getParameter("description");
                    String amountStr = request.getParameter("amount");
                    
                    if (description == null || amountStr == null) {
                        request.setAttribute("mess2", "Invalid input. Please fill in all required fields.");
                        request.getRequestDispatcher("Bill.jsp").forward(request, response);
                        return;
                    }

                    Double amount = Double.parseDouble(amountStr);
                    int status = Integer.parseInt(request.getParameter("Status"));
                    Timestamp createdDate = new Timestamp(System.currentTimeMillis());
                    int deptId = Integer.parseInt(request.getParameter("deptId"));

                    Debt_Details debtR = new Debt_Details(0, deptId, amount, description, createdDate, user.getUserName(), 0, null, null, status);
                    int n = daoDebt.addDebtRepayment(debtR);

                    if (n == 0) {
                        request.setAttribute("mess2", "Failed to create a new bill. Please try again.");
                        request.getRequestDispatcher("Bill.jsp").forward(request, response);
                        return;
                    }

                    response.sendRedirect("HomeControl");
            }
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

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}