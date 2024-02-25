<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%@ page import="java.io.IOException" %>
<%@ page import="controller.CaptchaServlet" %>
<!doctype html>
<html lang="en">
    <head>
        <title>Login form</title>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">

        <link href="https://fonts.googleapis.com/css?family=Lato:300,400,700&display=swap" rel="stylesheet">

        <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">

        <link rel="stylesheet" href="css/style.css">

        <script src="js/jquery.min.js"></script>
        <script src="js/popper.js"></script>
        <script src="js/bootstrap.min.js"></script>
        <script src="js/main.js"></script>

    </head>
    <body>

        <section class="ftco-section">
            <div class="container">
                <div class="row justify-content-center">
                    <div class="col-md-6 text-center mb-5">
                        <h2 class="heading-section">INFORMATION</h2>
                    </div>
                </div>
                <div class="row justify-content-center">
                    <div class="col-md-7 col-lg-5">
                        <div class="wrap">
                            <div class="img" style="background-image: url(images/anh.jpg);"></div>
                            <div class="login-wrap p-4 p-md-5">
                                <div class="d-flex">
                                    <div class="w-100">
                                        <h3 class="mb-4"><b>User: ${sessionScope.user.fullName}</b></h3>
                                    </div>
                                </div>

                                <form action="userControlURL" method="post">
                                    <input type="hidden" name="service" value="updateUser">
                                    <div class="form-group mt-3">
                                        <input name="fullName" type="text" class="form-control" value="${sessionScope.user.fullName}">
                                        <label for="fullName">Full Name</label>
                                    </div>
                                    <div class="form-group mt-3">
                                        <input name="userName" type="text" class="form-control" value="${sessionScope.user.userName}" readonly>
                                        <label for="userName">Username</label>
                                    </div>
                                    <div class="form-group mt-3">
                                        <input name="email" type="text" class="form-control" value="${sessionScope.user.email}" readonly>
                                        <label for="email">Email</label>
                                    </div>
                                    <div class="form-group mt-3">
                                        <input name="phone" type="text" class="form-control" value="${sessionScope.user.phone}">
                                        <label for="address">Phone</label>
                                    </div>
                                    <div class="form-group mt-3">
                                        <input name="address" type="text" class="form-control" value="${sessionScope.user.address}">
                                        <label for="address">Address</label>
                                    </div>

                                    <div>
                                        <input type="submit" name ="submit" value="update" />
                                        <input type="reset" value="Clear" />                                                                           
                                    </div>
                                </form>
                                <div class="form-group">
                                    <a href="HomeControl"><button class="form-control btn btn-primary rounded submit px-3">Come Back</button></a>
                                </div>
                                
                                <b class="text-center"><a href="userControlURL?service=deleteUser">Delete Account ?</a></b>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </section>

    </body>
</html>
