<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%@ page import="java.io.IOException" %>
<%@ page import="controller.CaptchaGenerator" %>
<!doctype html>
<html lang="en">
    <head>
        <title>Login form</title>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">

        <link href="https://fonts.googleapis.com/css?family=Lato:300,400,700&display=swap" rel="stylesheet">

        <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">

        <link rel="stylesheet" href="css/style.css">
        <style>

            .captcha-container {
                display: inline-block;
                margin-right: 10px;
            }

            .error-message {
                color: red;
                font-weight: bold;
            }
        </style>

    </head>
    <body>
        <section class="ftco-section">
            <div class="container">
                <div class="row justify-content-center">
                    <div class="col-md-6 text-center mb-5">
                        <h2 class="heading-section">REGISTER</h2>
                    </div>
                </div>
                <div class="row justify-content-center">
                    <div class="col-md-7 col-lg-5">
                        <div class="wrap">
                            <div class="img" style="background-image: url(images/bg-1.jpg);"></div>
                            <div class="login-wrap p-4 p-md-5">
                                <div class="d-flex">
                                    <div class="w-100">
                                        <h3 class="mb-4">Sign up</h3>
                                    </div>
                                    <div class="w-100">
                                        <p class="social-media d-flex justify-content-end">
                                            <a href="#" class="social-icon d-flex align-items-center justify-content-center"><span class="fa fa-facebook"></span></a>
                                            <a href="https://accounts.google.com/o/oauth2/auth?scope=profile&redirect_uri=http://localhost:9999/ISP391/LoginGoogle&response_type=code
                                               &client_id=240808577853-c2l8cm54g27qfcbam1b736ggtivlagjn.apps.googleusercontent.com" class="social-icon d-flex align-items-center justify-content-center"><span class="fa fa-google" aria-hidden="true"></span></a>
                                        </p>
                                    </div>
                                </div>
                                <form action="SignUp" class="signin-form">
                                    <input type="hidden" name="service" value="signup">
                                    <div class="form-group mt-3">
                                        <input name="fullName" type="text" class="form-control" required>
                                        <label class="form-control-placeholder" for="fullName">Full Name</label>
                                    </div>
                                    <div class="form-group mt-3">
                                        <input name="userName" type="text" class="form-control" required>
                                        <label class="form-control-placeholder" for="userName">Username</label>
                                    </div>
                                    <div class="form-group mt-3">
                                        <input name="email" type="text" class="form-control" required>
                                        <label class="form-control-placeholder" for="email">Email</label>
                                    </div>
                                    <div class="form-group mt-3">
                                        <input name="phone" type="text" class="form-control" required>
                                        <label class="form-control-placeholder" for="address">Phone</label>
                                    </div>
                                    <div class="form-group mt-3">
                                        <input name="address" type="text" class="form-control" required>
                                        <label class="form-control-placeholder" for="address">Address</label>
                                    </div>
                                    <div class="form-group">
                                        <input name="pass" id="password-field" type="password" class="form-control" required>
                                        <label class="form-control-placeholder" for="password">Password</label>
                                        <span toggle="#password-field" class="fa fa-fw fa-eye field-icon toggle-password"></span>
                                    </div>
                                    <div>
                                        <img id="captchaImage" src="CaptchaServlet" alt="Captcha Image">                                        
                                        <button class="btn btn-primary btn-lg" onclick="refreshCaptcha()">Refresh</button>
                                    </div>

                                    <div >                          
                                        <label for="userEnteredCaptcha">Verify Captcha:</label>
                                        <input type="text" name="userEnteredCaptcha" id="userEnteredCaptcha" class="form-control" required>                                    
                                    </div>
                                    <p class ="text-danger">${mess1}</p>
                                    <div class="form-group">
                                        <button type="submit" class="form-control btn btn-primary rounded submit px-3" name="submit">Sign Up</button>
                                    </div>
                                    <div class="form-group d-md-flex">
                                        <div class="w-50 text-left">
                                            <label class="checkbox-wrap checkbox-primary mb-0">Remember Me
                                                <input type="checkbox" checked>
                                                <span class="checkmark"></span>
                                            </label>
                                        </div>
                                        <div class="w-50 text-md-right">
                                            <a href="#">Forgot Password</a>
                                        </div>
                                    </div>
                                    <p class="text-center">Have a count? <a data-toggle="tab" href="login">Sign In</a></p>                                    
                                </form>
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

    </body>
</html>

