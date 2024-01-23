/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DaoSignUp;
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
import java.sql.Timestamp;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeUtility;
import until.HashPass;
import com.sun.mail.util.MailLogger;

/**
 *
 * @author QUYNH TRANG
 */
@WebServlet(name = "SingUpControl", urlPatterns = {"/SignUp"})
public class SingUpControl extends HttpServlet {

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
            DaoSignUp daoSign = new DaoSignUp();
            String service = request.getParameter("service");
            HttpSession mySession = request.getSession();
            if (service.equals("signup")) {
                String submit = request.getParameter("submit");
                String st = "";
                if (submit.equals("submitInfo")) {
                    String fullName = request.getParameter("fullName");
                    String userName = request.getParameter("userName");
                    String password = request.getParameter("pass");
                    String address = request.getParameter("address");
                    String phone = request.getParameter("phone");
                    String email = request.getParameter("email");
                    Users user = daoSign.getUserName(userName);
                    String hashedPassword = HashPass.toSHA1(password);
                    int isAdmin = 0;
                    Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
                    Users newUser = new Users(0, fullName, userName, hashedPassword, address, phone, email, 
                            isAdmin, currentTimestamp, null, null, 0, null, null);
                    
                    if (user == null) {
                        
                        Random random = new Random();
                        String code = String.format("%06d", random.nextInt(999999));
                        String toEmail = email;
                        String fromEmail = "hungbluebanana@gmail.com";
                        String passworEmail = "ciyp rkbl awio fkdg";

                        try {
                            // config email
                            Properties pr = new Properties();
                            pr.setProperty("mail.smtp.host", "smtp.gmail.com");
                            pr.setProperty("mail.smtp.auth", "true");
                            pr.setProperty("mail.smtp.starttls.enable", "true");
                            pr.setProperty("mail.smtp.port", "587");
                            pr.put("mail.smtp.socketFactory.port", "587");
                            pr.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");

                            // get Session 
                            Session session = Session.getInstance(pr, new Authenticator() {
                                @Override
                                protected PasswordAuthentication getPasswordAuthentication() {
                                    return new PasswordAuthentication(fromEmail, passworEmail);
                                }
                            });

                            Message message = new MimeMessage(session);
                            message.setHeader("Content-type", "text/plain; charset=UTF-8");
                            message.setFrom(new InternetAddress(fromEmail));
                            message.setRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
                            String encodedSubject = MimeUtility.encodeText("[Thông báo] - Xác nhận email!", "UTF-8", "B");
                            message.setSubject(encodedSubject);
                            message.setText("your OTP code to verify is: " + code);

                            // send message
                            ExecutorService executorService = Executors.newSingleThreadExecutor();
                            executorService.execute(() -> {
                                try {
                                    Transport.send(message);
                                    System.out.println("message sent successfully");
                                } catch (MessagingException e) {
                                    e.printStackTrace();
                                }
                            });
                            executorService.shutdown();
                        } catch (javax.mail.MessagingException e) {
                            e.printStackTrace();
                        }
                        
                        RequestDispatcher dispatcher = request.getRequestDispatcher("VerifyEmail.jsp");
                        request.setAttribute("message", "OTP is sent to your email id");
                        mySession.setAttribute("otp", code);
                        mySession.setAttribute("newUser", newUser);
                        dispatcher.forward(request, response);

                    }else {
                        st = "Unsuccessful! Sign up again please";
                        request.setAttribute("mess1", st);
                        response.sendRedirect("/SignUp.jsp");
                    }
                    
                }
                else if (submit.equals("verify")) {
                        String value = request.getParameter("otp");
                        String otp = (String) mySession.getAttribute("otp");

                        RequestDispatcher dispatcher = null;

                        if (value.equals(otp)) {
                            Users newUser = (Users)mySession.getAttribute("newUser");
                            int n = daoSign.insertUsers(newUser);
                            request.setAttribute("mess1", "Register successful!");
                            dispatcher = request.getRequestDispatcher("Login.jsp");
                            dispatcher.forward(request, response);

                        } else {
                            request.setAttribute("message", "Wrong otp");
                            dispatcher = request.getRequestDispatcher("VerifyEmail.jsp");
                            dispatcher.forward(request, response);
                        }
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
