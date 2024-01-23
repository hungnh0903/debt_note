<!doctype html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%@ page import="java.io.IOException" %>
<%@ page import="controller.CaptchaServlet" %>
<html>
    <head>
        <meta charset='utf-8'>
        <meta name='viewport' content='width=device-width, initial-scale=1'>
        <title>Forgot Password</title>
        
        <link rel="stylesheet" href="https://unpkg.com/bootstrap@5.3.2/dist/css/bootstrap.min.css">
        <link rel="stylesheet" href="https://unpkg.com/bs-brain@2.0.3/components/password-resets/password-reset-4/assets/css/password-reset-4.css">
    </head>
    <body>
        <!-- Password Reset 4 - Bootstrap Brain Component -->
        <section class="p-3 p-md-4 p-xl-5">
            <div class="container">
                <div class="card border-light-subtle shadow-sm">
                    <div class="row g-0">
                        <div class="col-12 col-md-6">
                            <img class="img-fluid rounded-start w-100 h-100 object-fit-cover" loading="lazy" src="images/bg-1.jpg" alt="BootstrapBrain Logo">
                        </div>
                        <div class="col-12 col-md-6">
                            <div class="card-body p-3 p-md-4 p-xl-5">
                                <div class="row">
                                    <div class="col-12">
                                        <div class="mb-5">
                                            <h2 class="h3">Password Reset</h2>
                                            <h3 class="fs-6 fw-normal text-secondary m-0">Provide the user name associated with your account to recover your password.</h3>
                                        </div>
                                    </div>
                                </div>
                                <form action="ForgotPassword" method="POST">
                                    <input type="hidden" name ="service" value="forgotPassword">
                                    <div class="row gy-3 gy-md-4 overflow-hidden">
                                        <div class="col-12">
                                            <label class="form-label">User Name</label>
                                            <input type="text" class="form-control" name="userName" id="userName" placeholder="User Name" required>
                                        </div>
                                        
                                        <div>
                                            <img id="captchaImage" src="CaptchaServlet" alt="Captcha Image">                                        
                                            <button class="btn btn-success btn-lg" onclick="refreshCaptcha()">Refresh</button>
                                        </div>
                                        <div>                          
                                            <label for="userEnteredCaptcha">Verify Captcha:</label>
                                            <input type="text" name="userEnteredCaptcha" id="userEnteredCaptcha" class="form-control" required>                                    
                                        </div>
                                        
                                        <p class ="text-danger">${mess1}</p>
                                        <div class="col-12">
                                            <div class="d-grid">
                                                <button class="btn bsb-btn-xl btn-success" type="submit">Reset Password</button>
                                            </div>
                                        </div>
                                    </div>
                                </form>
                                <div class="row">
                                    <div class="col-12">
                                        <hr class="mt-5 mb-4 border-secondary-subtle">
                                        <div class="d-flex gap-2 gap-md-4 flex-column flex-md-row justify-content-md-end">
                                            <a href="Login.jsp" class="link-secondary text-decoration-none">Back to Login</a>
                                            <a href="SignUp.jsp" class="link-secondary text-decoration-none">Register</a>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </section>

        <script>
            function refreshCaptcha() {
                document.getElementById("captchaImage").src = "CaptchaServlet?" + new Date().getTime();
            }
        </script>
        <script src="js/jquery.min.js"></script>
        <script src="js/popper.js"></script>
        <script src="js/bootstrap.min.js"></script>
        <script src="js/main.js"></script>
        <script type='text/javascript'
        src='https://stackpath.bootstrapcdn.com/bootstrap/4.1.1/js/bootstrap.bundle.min.js'></script>
    </body>
</html>