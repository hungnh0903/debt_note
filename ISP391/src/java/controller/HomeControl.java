/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DaoDebt;
import dao.DAOMessage;
import dao.DAOUser;
import dao.DaoReciever;
import entity.Debtors;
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
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author QUYNH TRANG
 */
@WebServlet(name = "HomeControl", urlPatterns = {"/HomeControl"})
public class HomeControl extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            String service = request.getParameter("service");
            DaoDebt daoDebt = new DaoDebt();
            DAOMessage daoMess = new DAOMessage();
            DaoReciever daoReciever = new DaoReciever();
            DAOUser daoUser = new DAOUser();
            HttpSession session = request.getSession();
            Users user = (Users) session.getAttribute("user");
            if (service == null) {
                service = "homePage";
            }
            if (service.equals("homePage")) {
                String indexStr = request.getParameter("index");
                String keyword = request.getParameter("keyword");
                String messDebt = request.getParameter("messDebt");
                String name = request.getParameter("name");
                String sortPartnerName = request.getParameter("sortPartnerName");
                String sortTotalAmount = request.getParameter("sortTotalAmount");
                String sortCreateDate = request.getParameter("sortCreateDate");
                ArrayList<Debtors> list = (ArrayList) request.getAttribute("list");

                int count;
                int index;
                ArrayList<Users> listDebtor = null;

                if (indexStr == null) {
                    index = 1;
                } else {
                    index = Integer.parseInt(indexStr);
                }
                if (messDebt == null) {
                    messDebt = "";
                }

                if (name != null && !name.equals("")) {
                    listDebtor = daoUser.searchUser(name,user.getUserName());
                } else {
                    name = "";
                }
                if (keyword != null && !keyword.isEmpty()) {
                    count = daoDebt.totalDebtSearchByName(user.getUid(), keyword);
                    list = daoDebt.filterAndSortDebtors(index, user.getUid(), keyword, sortPartnerName, sortTotalAmount, sortCreateDate);
                } else {
                    list = daoDebt.filterAndSortDebtors(index, user.getUid(), "", sortPartnerName, sortTotalAmount, "sortByCreateDateDesc");
                    count = daoDebt.totalDebtSearchByName(user.getUid(), "");
                }
                int endPage = count / 5;
                if (count % 5 != 0) {
                    endPage++;
                }
                if (user != null) {
                    ResultSet rs = daoMess.getMessages("SELECT\n"
                            + "    noti.*, \n"
                            + "    user2.userName, \n"
                            + "    uno.isDelete AS 'unoDelete', \n"
                            + "    uno.id AS 'unoID',\n"
                            + "    debtors.isConfirm AS 'DebtConfirm', \n"
                            + "    detail.isConfirm AS 'DetailConfirm',\n"
                            + "    CASE \n"
                            + "        WHEN DATE(uno.createdAt) = DATE(NOW()) THEN\n"
                            + "            CONCAT(HOUR(TIMEDIFF(NOW(), uno.createdAt)), ' hour ', MINUTE(TIMEDIFF(NOW(), uno.createdAt)), ' minutes')\n"
                            + "        ELSE CONCAT(timestampdiff(DAY, uno.createdAt, NOW()), ' day')\n"
                            + "    END AS 'timeSend'\n"
                            + "FROM \n"
                            + "    User_notifications uno \n"
                            + "INNER JOIN \n"
                            + "    Notifications noti ON uno.messageID = noti.id\n"
                            + "INNER JOIN \n"
                            + "    Users user1 ON user1.id = uno.userID \n"
                            + "INNER JOIN \n"
                            + "    Users user2 ON user2.id = noti.senderID \n"
                            + "LEFT JOIN \n"
                            + "    debtors ON noti.messageType = 'Debtors' AND debtors.id = noti.note\n"
                            + "LEFT JOIN \n"
                            + "    debt_detail detail ON noti.messageType <> 'Debtors' AND detail.debtorID = debtors.id\n"
                            + "WHERE \n"
                            + "    uno.userID = " + user.getUid() + " AND uno.isDelete = 0\n"
                            + "GROUP BY \n"
                            + "    noti.id\n"
                            + "ORDER BY \n"
                            + "    uno.createdAt DESC;");
                    request.setAttribute("rs_noti", rs);

                } else {
                    ResultSet rs = daoMess.getMessages("SELECT noti.*, user2.userName, uno.isDelete, uno.id AS 'unoID',\n"
                            + "CASE \n"
                            + "        WHEN DATE(uno.createdAt) = DATE(NOW()) THEN\n"
                            + "            CONCAT(HOUR(TIMEDIFF(NOW(), uno.createdAt)), ' hour ', MINUTE(TIMEDIFF(NOW(), uno.createdAt)), ' minutes')\n"
                            + "        ELSE CONCAT(timestampdiff(DAY, uno.createdAt, NOW()), ' day')\n"
                            + "    END AS 'timeSend'\n"
                            + " FROM IS1704_ISP391_G2_1.User_notifications uno inner JOIN IS1704_ISP391_G2_1.Notifications noti ON uno.messageID = noti.id\n"
                            + " INNER JOIN IS1704_ISP391_G2_1.Users user1 ON user1.id = uno.userID INNER JOIN IS1704_ISP391_G2_1.Users user2 ON user2.id = noti.senderID \n"
                            + " WHERE user1.id = 0 AND uno.isDelete = 0\n"
                            + " order by uno.createdAt desc;");
                    request.setAttribute("rs_noti", rs);
                }
                
                request.setAttribute("keyword", keyword);
                request.setAttribute("index", index);
                request.setAttribute("list", list);
                request.setAttribute("endPage", endPage);
                request.setAttribute("count", count);
                request.setAttribute("messDebt", messDebt);
                request.setAttribute("name", name);
                request.setAttribute("listDebtor", listDebtor);
                request.setAttribute("sortPartnerName", sortPartnerName);
                request.setAttribute("sortTotalAmount", sortTotalAmount);
                request.setAttribute("sortCreateDate", sortCreateDate);
                RequestDispatcher dispath = request.getRequestDispatcher("Home.jsp");
                dispath.forward(request, response);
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
