/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DAOMessage;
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
import dao.DaoDebt_Details;
import entity.Debt_Details;

@WebServlet(name = "DebtController", urlPatterns = {"/DebtController"})
public class DebtController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DaoDebt daoDebt = new DaoDebt();
        DAOUser daoUser = new DAOUser();
        DaoDebt_Details daoDebt_Detail = new DaoDebt_Details();
        DAOMessage daoMess = new DAOMessage();
        String service = request.getParameter("service");
        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        String messDebt = null;

        if (service.equals("addDebt")) {
            String submit = request.getParameter("submit");
            if (submit != null) {
                String partName = request.getParameter("partName");
                String address = request.getParameter("address");
                String phone = request.getParameter("phone");
                String email = request.getParameter("email");
                Timestamp createdDate = new Timestamp(System.currentTimeMillis());
                String description = request.getParameter("description");

                // Validate format phone and email
                boolean isPhoneValid = phone == null || phone.trim().isEmpty() || phone.matches("^\\d{1,11}$");
                boolean isEmailValid = email == null || email.trim().isEmpty() || email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z|a-z]{2,}$");
                boolean isNameValid = partName != null;

                // add debtor dont use app
                if (isPhoneValid && isEmailValid && isNameValid) {
                    Debtors debt = new Debtors(0, user.getUid(), partName, address, phone, email,
                            0, createdDate, user.getUserName(), 0, null, null, description, 0, 1);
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
                String debtorUserID = request.getParameter("debtorUserID");
                Users userDebtor = daoUser.getUser("SELECT * FROM Users WHERE id = " + debtorUserID);
                Debtors debtorInList = daoDebt.getDebtorInList(userDebtor.getUid(), user.getUid());
                // check this new debtor is exist in list
                if (debtorInList != null) {
                    messDebt = "This debtor is already exist in your list";
                    response.sendRedirect("HomeControl?messDebt=" + messDebt);
                } else {
                    Timestamp createdDate = new Timestamp(System.currentTimeMillis());
                    // add debtor for user
                    Debtors debt = new Debtors(0, user.getUid(), userDebtor.getFullName(), userDebtor.getAddress(), userDebtor.getPhone(), userDebtor.getEmail(),
                            0, createdDate, user.getUserName(), 0, null, null, null, userDebtor.getUid(), 0);
                    int n = daoDebt.addDebt(debt);
                    Debtors creditor = daoDebt.selectDebtorId(debt.getUid(), debt.getCreatedDate());
                    if (creditor != null) {
                    daoMess.addNotiNewCreditor(creditor);
                    } else {
                        return;
                    }
                    // add user infor to debtor
                    Debtors debtOfDebtor = new Debtors(0, userDebtor.getUid(), user.getFullName(), user.getAddress(), user.getPhone(), user.getEmail(),
                            0, createdDate, user.getUserName(), 0, null, null, null, user.getUid(), 0);
                    int m = daoDebt.addDebt(debtOfDebtor);
                    Debtors debtor = daoDebt.selectDebtorId(debtOfDebtor.getUid(), debtOfDebtor.getCreatedDate());                    
                    if (debtor != null) {
                    daoMess.addNotiNewCreditor(debtor);
                    } else {
                        return;
                    }
                    response.sendRedirect("HomeControl");

                }
            }
        }
        // update debtor infor
        if (service.equals("updateDebt")) {
            String submit = request.getParameter("submit");
            int index = Integer.parseInt(request.getParameter("index"));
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
                int endPage = count / 5;
                if (count % 5 != 0) {
                    endPage++;
                }

                ArrayList<Debtors> list = daoDebt.pagingDebt(index, user.getUid());
                request.setAttribute("index", index);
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

                if (isPhoneValid && isEmailValid && isNameValid) {
                    debt.setPartnerName(partName);
                    debt.setPartnerAddress(address);
                    debt.setPartnerPhone(phone);
                    debt.setPartnerEmail(email);
                    debt.setDescription(description);
                    int n = daoDebt.updateDebt(debt);
                    if (n > 0) {
                        response.sendRedirect("HomeControl?index="+index);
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
                    ArrayList<Debtors> list = daoDebt.pagingDebt(index, user.getUid());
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

                    int count = daoDebt.totalDebt(user.getUid());
                    int endPage = count / 5;
                    if (count % 5 != 0) {
                        endPage++;
                    }
                    request.setAttribute("endPage", endPage);
                    request.setAttribute("count", count);
                    request.setAttribute("index", index);
                    request.setAttribute("debtID", debtID);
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
        if (service.equals("searchDebtor")) {
            String name = request.getParameter("name").trim();
            messDebt = "  ";
            response.sendRedirect("HomeControl?name=" + name + "&messDebt=" + messDebt);
        }
        
//        if (service.equals("confirmDebtor")) {
//            int id = Integer.parseInt(request.getParameter("note"));
//            String messType = request.getParameter("messageType");
//            if (messType.equals("Debtors")) {
//                daoDebt.updateConfirmDebtor(id);
//            } else if (messType.equals("Debt")) {
//                daoDebt_Detail.updateConfirmDebtDetail(id);
//                daoDebt.updateConfirmDebtor(id);
//            } else {
//                response.sendRedirect("HomeControl");
//            }
//            response.sendRedirect("HomeControl");
//        }

        if (service.equals("confirmDebtor")) {
            int id = Integer.parseInt(request.getParameter("note"));
            String messType = request.getParameter("messageType");
            if (messType.equals("Debtors")) {
                Debtors debtor = daoDebt.getDebtor(id);
                Debtors debtorReciever = daoDebt.getDebtorByUserName(debtor.getDebtorID(), debtor.getUid());
                daoDebt.updateConfirmDebtor(id);
                daoDebt.updateConfirmDebtor(debtorReciever.getDebtID());
                
            } else if (messType.equals("Debt")) {
                daoDebt_Detail.updateConfirmDebtDetail(id);
                daoDebt.updateConfirmDebtor(id);
                Debt_Details debtDetail = daoDebt_Detail.findDebtDetailByID(id);
                // calculate for sender
                Debtors debtor = daoDebt.getDebtor(debtDetail.getDeptId());
                int status = debtDetail.getStatus();
                double amount = debtDetail.getAmount();
                if (status == 0) {
                    amount = amount * -1;
                } 
                Double newTotalAmount = debtor.getTotalAmount() + amount;
                int m = daoDebt_Detail.calTotalAmount(debtor.getDebtID(), newTotalAmount);
                // calculate for reciver
                daoDebt_Detail.updateConfirmDebtDetail(id+1);
                Debtors debtorReciver = daoDebt.getDebtorByUserName(debtor.getUid(), debtor.getDebtorID());
                double newTotalAmountReciver = newTotalAmount * -1;
                int n = daoDebt_Detail.calTotalAmount(debtorReciver.getDebtID(), newTotalAmountReciver);
            } else {
                response.sendRedirect("HomeControl");
            }
            response.sendRedirect("HomeControl");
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
