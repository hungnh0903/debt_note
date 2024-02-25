/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DaoDebt;
import dao.DAOUser;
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
import java.util.Properties;
import java.util.Random;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeUtility;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.mail.MessagingException;
import until.HashPass;

/**
 *
 * @author ASUS
 */
@WebServlet(name = "ForgotPassword", urlPatterns = {"/ForgotPassword"})
public class ForgotPassword extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String service = request.getParameter("service");
        DAOUser dao = new DAOUser();
        HttpSession mySession = request.getSession();
        if (service.equals("changePassword")) {
            String submit = request.getParameter("submit");
            if (submit == null) {
                RequestDispatcher dispatcher = request.getRequestDispatcher("ChangePassword.jsp");
                request.setAttribute("header", "Change Password");
                dispatcher.forward(request, response);
            } else {
                String oldPassword = request.getParameter("oldPassword");
                String newPassword = request.getParameter("newPassword");
                Users user = (Users) mySession.getAttribute("user");
                RequestDispatcher dispatcher;

                if (HashPass.toSHA1(oldPassword).equals(user.getPassword())) {
                    String newHashPassword = HashPass.toSHA1(newPassword);
                    int n = dao.resetPassword(newHashPassword, user.getUid());
                    if (n > 0) {
                        response.sendRedirect("HomeControl?index=1");
                    } else {
                        request.setAttribute("mess1", "Reset Failed");
                        dispatcher = request.getRequestDispatcher("ChangePassword.jsp");
                        dispatcher.forward(request, response);
                    }
                } else {
                    request.setAttribute("mess1", "Reset failed because old password is wrong");
                    dispatcher = request.getRequestDispatcher("ChangePassword.jsp");
                    dispatcher.forward(request, response);
                }
            }
        }
        // reset password
        if (service.equals("forgotPassword")) {
            Random random = new Random();
            String code = String.format("%06d", random.nextInt(999999));
            String userName = request.getParameter("userName");
            Users user = dao.getUser("SELECT * FROM Users WHERE userName = '" + userName + "'");
            String userEnteredCaptcha = request.getParameter("userEnteredCaptcha");
            String actualCaptcha = (String) mySession.getAttribute("captcha");

            // check user enter captcha
            if (userEnteredCaptcha.equals(actualCaptcha)) {
                // check user name
                if (user == null) {
                    request.setAttribute("mess1", "Invalide username. Please try again!!!");
                    request.getRequestDispatcher("ForgotPassword.jsp").forward(request, response);
                } else {
                    String toEmail = user.getEmail();
                    String fromEmail = "hungbluebanana@gmail.com";
                    String password = "ciyp rkbl awio fkdg";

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
                                return new PasswordAuthentication(fromEmail, password);
                            }
                        });

                        Message message = new MimeMessage(session);
                        message.setHeader("Content-type", "text/plain; charset=UTF-8");
                        message.setFrom(new InternetAddress(fromEmail));
                        message.setRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
                        String encodedSubject = MimeUtility.encodeText("[Thông báo] - Lấy lại mật khẩu qua email!", "UTF-8", "B");
                        message.setSubject(encodedSubject);
                        //message.setSubject("[Thông báo] - Lấy lại mật khẩu qua email!");
                        message.setText("your OTP code is: " + code);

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
                    RequestDispatcher dispatcher = request.getRequestDispatcher("InputCode.jsp");
                    request.setAttribute("message", "OTP is sent to your email id");
                    mySession.setAttribute("otp", code);
                    mySession.setAttribute("email", toEmail);
                    mySession.setAttribute("user", user);
                    dispatcher.forward(request, response);
                }
            } else {
                // Captcha is incorrect, show an error message and generate a new captcha
                request.setAttribute("mess1", "Incorrect Captcha. Please try again.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("ForgotPassword.jsp");
                dispatcher.forward(request, response);
            }
        }

        // validate otp code
        if (service.equals("validateOtp")) {
            String value = request.getParameter("otp");
            String otp = (String) mySession.getAttribute("otp");

            RequestDispatcher dispatcher = null;

            if (value.equals(otp)) {
                request.setAttribute("email", request.getParameter("email"));
                request.setAttribute("header", "Reset Password");
                dispatcher = request.getRequestDispatcher("NewPassword.jsp");
                dispatcher.forward(request, response);

            } else {
                request.setAttribute("message", "Wrong otp");
                dispatcher = request.getRequestDispatcher("InputCode.jsp");
                dispatcher.forward(request, response);
            }
        }

        // enter new password
        if (service.equals("newPassword")) {
            String newPassword = request.getParameter("password");

            Users user = (Users) mySession.getAttribute("user");
            RequestDispatcher dispatcher = null;
            if (newPassword != null) {
                String newHashPassword = HashPass.toSHA1(newPassword);
                int n = dao.resetPassword(newHashPassword, user.getUid());
                if (n > 0) {
                    request.setAttribute("mess1", "Reset Success");
                    dispatcher = request.getRequestDispatcher("Login.jsp");
                } else {
                    request.setAttribute("mess1", "Reset Failed");
                    dispatcher = request.getRequestDispatcher("Login.jsp");
                }
                dispatcher.forward(request, response);
            } else {
                request.setAttribute("mess1", "Reset failed because new password is null");
                dispatcher = request.getRequestDispatcher("Login.jsp");
                dispatcher.forward(request, response);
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
