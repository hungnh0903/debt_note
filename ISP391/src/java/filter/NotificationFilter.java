/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package filter;

import dao.DAOMessage;
import dao.DAOUser;
import dao.DaoReciever;
import entity.Users;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.ResultSet;

/**
 *
 * @author QUYNH TRANG
 */
@WebFilter("/*")
public class NotificationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public void doFilter(ServletRequest sr, ServletResponse sr1, FilterChain fc) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) sr;
        DAOMessage daoMess = new DAOMessage();
        DaoReciever daoReciever = new DaoReciever();
        HttpSession session = request.getSession();
        DAOUser daoUser = new DAOUser();
        Users user = (Users) session.getAttribute("user");
        if (user == null) {
            ResultSet rs_noti = daoMess.getMessages("SELECT noti.*, user2.userName, uno.isDelete, uno.id AS 'unoID',\n"
                    + "CASE \n"
                    + "        WHEN DATE(uno.createdAt) = DATE(NOW()) THEN\n"
                    + "            CONCAT(HOUR(TIMEDIFF(NOW(), uno.createdAt)), ' hour ', MINUTE(TIMEDIFF(NOW(), uno.createdAt)), ' minutes')\n"
                    + "        ELSE CONCAT(timestampdiff(DAY, uno.createdAt, NOW()), ' day')\n"
                    + "    END AS 'timeSend'\n"
                    + " FROM IS1704_ISP391_G2_1.User_notifications uno inner JOIN IS1704_ISP391_G2_1.Notifications noti ON uno.messageID = noti.id\n"
                    + " INNER JOIN IS1704_ISP391_G2_1.Users user1 ON user1.id = uno.userID INNER JOIN IS1704_ISP391_G2_1.Users user2 ON user2.id = noti.senderID \n"
                    + " WHERE user1.id = 0 AND uno.isDelete = 0\n"
                    + " order by uno.createdAt desc;");
            request.setAttribute("rs_noti", rs_noti);
            fc.doFilter(sr, sr1);
        } else {
            ResultSet rs_noti = daoMess.getMessages("SELECT noti.*, user2.userName, uno.isDelete, uno.id AS 'unoID',"
                    + "  CASE \n"
                    + "        WHEN DATE(uno.createdAt) = DATE(NOW()) THEN\n"
                    + "            CONCAT(HOUR(TIMEDIFF(NOW(), uno.createdAt)), ' hour ', MINUTE(TIMEDIFF(NOW(), uno.createdAt)), ' minutes')\n"
                    + "        ELSE CONCAT(timestampdiff(DAY, uno.createdAt, NOW()), ' day')\n"
                    + "    END AS 'timeSend' "
                    + "FROM IS1704_ISP391_G2_1.User_notifications uno inner JOIN IS1704_ISP391_G2_1.Notifications noti ON uno.messageID = noti.id\n"
                    + " INNER JOIN IS1704_ISP391_G2_1.Users user1 ON user1.id = uno.userID INNER JOIN IS1704_ISP391_G2_1.Users user2 ON user2.id = noti.senderID \n"
                    + " WHERE user1.id = " + user.getUid() + " AND uno.isDelete = 0  "
                    + "order by uno.createdAt desc");
            request.setAttribute("rs_noti", rs_noti);
            fc.doFilter(sr, sr1);
        }
    }

    @Override
    public void destroy() {
        Filter.super.destroy(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

}
