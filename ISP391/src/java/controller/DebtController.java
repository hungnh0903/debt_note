/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import entity.Debt;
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
import java.util.logging.Level;
import java.util.logging.Logger;
import dao.DAODebt;

@WebServlet(name = "DebtController", urlPatterns = {"/DebtController"})
public class DebtController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DAODebt daoDebt = new DAODebt();
        String service = request.getParameter("service");
        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        if (service.equals("paging")) {
            int index = Integer.parseInt(request.getParameter("index"));
            String keyword = request.getParameter("keyword");
            ArrayList<Debt> list = new ArrayList<>();
            int count, endPage;
            if (keyword == null || keyword.isEmpty()) {
                count = daoDebt.totalDebt(user.getUid());
                endPage = count / 3;
                if (count % 3 != 0) {
                    endPage++;
                    list = daoDebt.pagingDebt(index, user.getUid());
                }
            } else {
                count = daoDebt.totalDebtSearch(user.getUid(), keyword);
                endPage = count / 3;
                if (count % 3 != 0) {
                    endPage++;
                }
                list = daoDebt.search(index, user.getUid(), keyword);
            }
            request.setAttribute("keyword", keyword);
            request.setAttribute("index", index);
            request.setAttribute("list", list);
            request.setAttribute("endPage", endPage);
            request.setAttribute("count", count);
            RequestDispatcher dispath = request.getRequestDispatcher("Home.jsp");
            dispath.forward(request, response);

        } else if (service.equals("addDebt")) {
            String submit = request.getParameter("submit");
            if (submit == null) {
                // get total page
                int count = daoDebt.totalDebt(user.getUid());
                int endPage = count / 3;
                if (count % 3 != 0) {
                    endPage++;
                }
                ArrayList<Debt> list = daoDebt.pagingDebt(1, user.getUid());
                request.setAttribute("index", 1);
                request.setAttribute("list", list);
                request.setAttribute("endPage", endPage);
                request.setAttribute("count", count);
                RequestDispatcher dispath = request.getRequestDispatcher("AddDebt.jsp");
                dispath.forward(request, response);

            } else {
                String partName = request.getParameter("partName");
                int partnerType = Integer.parseInt(request.getParameter("partnerType"));
                String address = request.getParameter("address");
                String phone = request.getParameter("phone");
                String email = request.getParameter("email");
                Timestamp createdDate = new Timestamp(System.currentTimeMillis());
                String date = request.getParameter("dueDate");
                Timestamp timestampDueDate = null;
                if (date != null) {
                    try {
                        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        Date dueDate = (Date) dateFormat.parse(date);
                        timestampDueDate = new Timestamp(dueDate.getTime());
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
                }
                Double amount = Double.parseDouble(request.getParameter("amount"));
                String description = request.getParameter("description");

                int count = daoDebt.totalDebt(user.getUid());
                int endPage = count / 3;
                if (count % 3 != 0) {
                    endPage++;
                }

                // Validate format phone and email
                boolean isPhoneValid = phone.isEmpty() || phone.matches("^\\d{1,11}$");
                boolean isEmailValid = email.isEmpty() || email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z|a-z]{2,}$");

                if (isPhoneValid && isEmailValid) {
                    Debt debt = new Debt(0, user.getUid(), partName, partnerType, address, phone, email,
                            amount, createdDate, user.getUserName(), 0, null, null, description, timestampDueDate);
                    int n = daoDebt.addDebt(debt);

                    if (n == 0) {
                        request.setAttribute("mess1", "Wrong information create new debt again!");
                        request.getRequestDispatcher("AddDebt.jsp").forward(request, response);
                    } else {
                        ArrayList<Debt> list = daoDebt.pagingDebt(1, user.getUid());
                        request.setAttribute("index", 1);
                        request.setAttribute("endPage", endPage);
                        request.setAttribute("list", list);
                        request.setAttribute("count", count);
                        request.getRequestDispatcher("Home.jsp").forward(request, response);
                    }
                } else {
                    ArrayList<Debt> list = daoDebt.pagingDebt(1, user.getUid());
                    request.setAttribute("index", 1);
                    request.setAttribute("endPage", endPage);
                    request.setAttribute("list", list);
                    if (!isPhoneValid && !isEmailValid) {
                        request.setAttribute("mess1", "Wrong phone number and email format, please try again!");
                    } else if(!isEmailValid){
                        request.setAttribute("mess1", "Wrong format email, please try again!");
                    } else {
                        request.setAttribute("mess1", "Wrong phone number, please try again!");
                    }
                    request.getRequestDispatcher("AddDebt.jsp").forward(request, response);
                }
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
