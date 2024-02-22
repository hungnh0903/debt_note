/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DAOMessage;
import dao.DAOUser;
import dao.DaoReciever;
import entity.Notification;
import entity.User_Notification;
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
import java.sql.Timestamp;
import java.util.Vector;

/**
 *
 * @author QUYNH TRANG
 */
@WebServlet(name = "MessControl", urlPatterns = {"/MessControl"})
public class MessControl extends HttpServlet {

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
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            DAOMessage daoMess = new DAOMessage();
            DaoReciever daoReciever = new DaoReciever();
            String service = request.getParameter("service");
            HttpSession session = request.getSession();
            DAOUser daoUser = new DAOUser();
            Users user = (Users) session.getAttribute("username");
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
            // hiển thị ra những thông báo chưa xóa của user
            if (service == null) {
                service = "mess";
            }
            if (service.equals("mess")) {
                if (user != null) {
                    request.setAttribute("rs", rs);

                    RequestDispatcher dispath = request.getRequestDispatcher("/Home.jsp");
                    dispath.forward(request, response);
                } else {
                    response.sendRedirect("/Login.jsp"); // hết phiên đăng nhập lại
                }
            }
            // ẩn thông báo
            if (service.equals("deleteMess")) {
                int messID = Integer.parseInt(request.getParameter("messID"));
                daoReciever.deleteNotification(user.getUid(), messID);
                request.getRequestDispatcher("MessControl?service=mess").forward(request, response);
            }

            if (service.equals("insertMess")) {
                int n = 0, m = 0;
                String messType = request.getParameter("messType");
                int senderID = user.getUid();
                String messContent = request.getParameter("messContent");
                Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
                Notification checkMess = daoMess.findBySender_Mess(senderID, messContent);
                String name = request.getParameter("userName");
                Users users = daoUser.selectUserByUserName(name);
                if (checkMess == null) {
                    Notification noti = new Notification(0, messType, senderID, messContent, currentTimestamp, 0, null, null);
                    n = daoMess.insertMess(noti);
                    String sql = " select * from IS1704_ISP391_G2_1.Notifications\n"
                            + " order by id desc";
                    Vector<Notification> message = daoMess.getAll(sql);
                    User_Notification uno = new User_Notification(0, users, message.get(0));
                    m = daoReciever.insertReciever(uno);
                    RequestDispatcher dispath = request.getRequestDispatcher("MessControl?service=mess");
                    dispath.forward(request, response);
                } else {
                    String sql = " select  * from IS1704_ISP391_G2_1.Notifications\n"
                            + " where senderID = " + senderID + " AND messageContent = '" + messContent + "'";
                    Vector<Notification> message = daoMess.getAll(sql);
                    User_Notification uno = new User_Notification(0, users, message.get(0));
                    m = daoReciever.insertReciever(uno);
                    RequestDispatcher dispath = request.getRequestDispatcher("MessControl?service=mess");
                    dispath.forward(request, response);
                }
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
