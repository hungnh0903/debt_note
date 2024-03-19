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
                String searchType = request.getParameter("searchType");
                String mess1 = (String) request.getAttribute("mess1");
                String messDebt = request.getParameter("messDebt");
                String name = request.getParameter("name");
                ArrayList<Debtors> list = (ArrayList) request.getAttribute("list");

                int count;
                int index;
                Double min = null;
                Double max = null;
                ArrayList<Users> listDebtor = null;
                
                if (indexStr == null) {
                    index = 1;
                } else {
                    index = Integer.parseInt(indexStr);
                }
                if (mess1 == null) {
                    mess1 = "";
                }
                if (messDebt == null) {
                    messDebt = "";
                }
                if (name != null && !name.equals("")) {
                    listDebtor = daoUser.searchUser(name,user.getUserName());
                } else {
                    name = "";
                }

                if ("name".equals(searchType)) { // Xử lý tìm kiếm theo tên
                    count = daoDebt.totalDebtSearchByName(user.getUid(), keyword);
                    list = daoDebt.searchByName(index, user.getUid(), keyword);
                } else if ("amount".equals(searchType) && mess1.isEmpty()) { // Xử lý tìm kiếm theo số lượng nợ
                    String minParam = request.getParameter("min");
                    String maxParam = request.getParameter("max");

                    if (minParam != null && !minParam.isEmpty()) {
                        min = Double.parseDouble(minParam);
                    }

                    if (maxParam != null && !maxParam.isEmpty()) {
                        max = Double.parseDouble(maxParam);
                    }
                    count = daoDebt.totalDebtSearchByAmount(user.getUid(), min, max);
                    list = daoDebt.searchByAmount(index, user.getUid(), min, max);
                } else { // Xử lý tìm kiếm thông thường
                    count = daoDebt.totalDebt(user.getUid());
                    list = daoDebt.pagingDebt(index, user.getUid());

                }
                int endPage = count / 5;
                if (count % 5 != 0) {
                    endPage++;
                }
                if (user != null) {
                    ResultSet rs = daoMess.getMessages("SELECT noti.*, user2.userName, uno.isDelete, uno.id AS 'unoID',"
                            + "  CASE \n"
                            + "        WHEN DATE(uno.createdAt) = DATE(NOW()) THEN\n"
                            + "            CONCAT(HOUR(TIMEDIFF(NOW(), uno.createdAt)), ' hour ', MINUTE(TIMEDIFF(NOW(), uno.createdAt)), ' minutes')\n"
                            + "        ELSE CONCAT(timestampdiff(DAY, uno.createdAt, NOW()), ' day')\n"
                            + "    END AS 'timeSend' "
                            + "FROM IS1704_ISP391_G2_1.User_notifications uno inner JOIN IS1704_ISP391_G2_1.Notifications noti ON uno.messageID = noti.id\n"
                            + " INNER JOIN IS1704_ISP391_G2_1.Users user1 ON user1.id = uno.userID INNER JOIN IS1704_ISP391_G2_1.Users user2 ON user2.id = noti.senderID \n"
                            + " WHERE user1.id = " + user.getUid() + " AND uno.isDelete = 0  "
                            + "order by uno.createdAt desc");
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
                request.setAttribute("searchType", searchType);
                request.setAttribute("keyword", keyword);
                request.setAttribute("min", min);
                request.setAttribute("max", max);
                request.setAttribute("index", index);
                request.setAttribute("list", list);
                request.setAttribute("endPage", endPage);
                request.setAttribute("count", count);
                request.setAttribute("mess1", mess1);
                request.setAttribute("messDebt", messDebt);
                request.setAttribute("name", name);
                request.setAttribute("listDebtor", listDebtor);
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
