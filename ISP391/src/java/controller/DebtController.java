/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DAOUser;
import entity.Debtors;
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
import dao.DaoDebt;

@WebServlet(name = "DebtController", urlPatterns = {"/DebtController"})
public class DebtController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DaoDebt daoDebt = new DaoDebt();
        DAOUser daoUser = new DAOUser();
        String service = request.getParameter("service");
        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        String messDebt = null;

        if (service.equals("addDebt")) {
            String debtorUserName = request.getParameter("debtorUserName").trim();
            String partName = request.getParameter("partName").trim();
            String address = request.getParameter("address").trim();
            String phone = request.getParameter("phone").trim();
            String email = request.getParameter("email").trim();
            Timestamp createdDate = new Timestamp(System.currentTimeMillis());
            String description = request.getParameter("description").trim();

            // Validate format phone and email
            boolean isPhoneValid = phone == null || phone.isEmpty() || phone.matches("^\\d{1,11}$");
            boolean isEmailValid = email == null || email.isEmpty() || email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z|a-z]{2,}$");
            boolean isNameValid = partName != null || !partName.isEmpty();

            // add debtor dont use app
            if (debtorUserName == null || debtorUserName.isEmpty()) {
                if (isPhoneValid && isEmailValid && isNameValid) {
                    Debtors debt = new Debtors(0, user.getUid(), partName, address, phone, email,
                            0, createdDate, user.getUserName(), 0, null, null, description, 0);
                    int n = daoDebt.addDebt(debt);

                    response.sendRedirect("HomeControl?index=1");
                } else {
                    ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());
                    request.setAttribute("index", 1);
                    request.setAttribute("list", list);
                    if (!isNameValid) {
                        request.getRequestDispatcher("HomeControl").forward(request, response);
                    }
                    if (!isPhoneValid && !isEmailValid) {
                        messDebt = "Wrong phone number and email format, please try again!";
                    } else if (!isEmailValid) {
                        messDebt = "Wrong format email, please try again!";
                    } else if (!isPhoneValid) {
                        messDebt = "Wrong phone number, please try again!";
                    }
                    response.sendRedirect("HomeControl?messDebt=" + messDebt);
                }

                // add debtor used app
            } else {
                Users debtor = daoUser.getUser("SELECT * FROM Users WHERE userName = '" + debtorUserName + "'");
                if (debtor == null) {
                    messDebt = "This user is invalid";
                    response.sendRedirect("HomeControl?messDebt=" + messDebt);
                } else {
                    if (isPhoneValid && isEmailValid && isNameValid) {
                        // add debtor for user
                        if (phone == null || phone.isEmpty()) {
                            phone = debtor.getPhone();
                        }
                        if (address == null || address.isEmpty()) {
                            address = debtor.getAddress();
                        }
                        if (email == null || email.isEmpty()) {
                            email = debtor.getEmail();
                        }
                        Debtors debt = new Debtors(0, user.getUid(), partName, address, phone, email,
                                0, createdDate, user.getUserName(), 0, null, null, description, debtor.getUid());
                        int n = daoDebt.addDebt(debt);
                        
                        // add user infor to debtor
                        Debtors debtOfDebtor = new Debtors(0, debtor.getUid(), user.getFullName(), user.getAddress(), user.getPhone(), user.getEmail(),
                                0, createdDate, user.getUserName(), 0, null, null, null, user.getUid());
                        int m = daoDebt.addDebt(debtOfDebtor);
                        response.sendRedirect("HomeControl?index=1");
                    } else {
                        ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());
                        request.setAttribute("index", 1);
                        request.setAttribute("list", list);
                        if (!isNameValid) {
                            request.getRequestDispatcher("HomeControl").forward(request, response);
                        }
                        if (!isPhoneValid && !isEmailValid) {
                            messDebt = "Wrong phone number and email format, please try again!";
                        } else if (!isEmailValid) {
                            messDebt = "Wrong format email, please try again!";
                        } else if (!isPhoneValid) {
                            messDebt = "Wrong phone number, please try again!";
                        }
                        response.sendRedirect("HomeControl?messDebt=" + messDebt);
                    }
                }
            }

        } else if (service.equals("updateDebt")) {
            String submit = request.getParameter("submit");
            if (submit == null) {
                int debtID = Integer.parseInt(request.getParameter("debtID"));
                Debtors debt = daoDebt.getDebtor(debtID);
                request.setAttribute("debtID", debtID);
                request.setAttribute("partName", debt.getPartnerName());
                request.setAttribute("address", debt.getPartnerAddress());
                request.setAttribute("email", debt.getPartnerEmail());
                request.setAttribute("phone", debt.getPartnerPhone());
                request.setAttribute("totalAmount", debt.getTotalAmount());
                request.setAttribute("description", debt.getDescription());

                int count = daoDebt.totalDebt(user.getUid());
                int endPage = count / 3;
                if (count % 3 != 0) {
                    endPage++;
                }

                ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());
                request.setAttribute("index", 1);
                request.setAttribute("list", list);
                request.setAttribute("endPage", endPage);
                request.setAttribute("count", count);

                RequestDispatcher dispath = request.getRequestDispatcher("UpdateDebt.jsp");
                dispath.forward(request, response);
            } else {
                int debtID = Integer.parseInt(request.getParameter("debtID"));
                String partName = request.getParameter("partName").trim();
                String address = request.getParameter("address").trim();
                String phone = request.getParameter("phone").trim();
                String email = request.getParameter("email").trim();
                Double totalAmount = Double.parseDouble(request.getParameter("amount"));
                String description = request.getParameter("description").trim();
                Debtors debt = daoDebt.getDebtor(debtID);
                // Validate format phone and email
                boolean isPhoneValid = phone == null || phone.isEmpty() || phone.matches("^\\d{1,11}$");
                boolean isEmailValid = email == null || email.isEmpty() || email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z|a-z]{2,}$");
                boolean isNameValid = partName != null;
                if (isNameValid && isEmailValid && isNameValid) {
                    debt.setPartnerName(partName);
                    debt.setPartnerAddress(address);
                    debt.setPartnerPhone(phone);
                    debt.setPartnerEmail(email);
                    debt.setDescription(description);
                    int n = daoDebt.updateDebt(debt);
                    if (n > 0) {
                        response.sendRedirect("HomeControl");
                    } else {
                        request.setAttribute("partName", partName);
                        request.setAttribute("address", address);
                        request.setAttribute("email", email);
                        request.setAttribute("phone", phone);
                        request.setAttribute("totalAmount", totalAmount);
                        request.setAttribute("description", description);
                        request.getRequestDispatcher("UpdateDebt.jsp").forward(request, response);
                    }
                } else {
                    ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());
                    request.setAttribute("index", 1);
                    request.setAttribute("list", list);
                    if (!isNameValid) {
                        request.getRequestDispatcher("HomeControl").forward(request, response);
                    }
                    if (!isPhoneValid && !isEmailValid) {
                        messDebt = "Wrong phone number and email format, please try again!";
                    } else if (!isEmailValid) {
                        messDebt = "Wrong format email, please try again!";
                    } else if (!isPhoneValid) {
                        messDebt = "Wrong phone number, please try again!";
                    }
                    request.setAttribute("partName", partName);
                    request.setAttribute("address", address);
                    request.setAttribute("email", email);
                    request.setAttribute("phone", phone);
                    request.setAttribute("totalAmount", totalAmount);
                    request.setAttribute("description", description);
                    request.setAttribute("messDebt", messDebt);
                    request.getRequestDispatcher("UpdateDebt.jsp").forward(request, response);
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
