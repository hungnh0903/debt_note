<%-- 
    Document   : Feedback
    Created on : Mar 4, 2024, 11:51:26 PM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
        <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/js/bootstrap.bundle.min.js">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.2.1/jquery.min.js">
        <link rel="stylesheet" href="https://use.fontawesome.com/releases/v5.7.2/css/all.css">
        <link rel="stylesheet" href="./css/feedback.css">
        <title>Feedback form</title>
    </head>
    <body>
        <form action="Feedback" method="post">
            <input type="hidden" name="service" value="sendfeedback">
            <div class="container d-flex justify-content-center">
                <div class="card mt-5 pb-5" style="width: 700px; height: 500px">
                    <div style="background-color: #00b300" class="d-flex flex-row justify-content-between p-3 adiv text-white">
                        <a href="HomeControl"><i class="fas fa-chevron-left"></i></a>
                        <span class="pb-3"><h5>Feedback</h5></span>
                        <a href="HomeControl"><i style="color: white" class="fas fa-times"></i></a>
                    </div>
                    <div class="mt-2 p-4 text-center">
                        <h6 class="mb-0">Your feedback help us to improve.</h6>
                        <small class="px-3">Please let us know about your experience.</small>
                        <div class="d-flex flex-row justify-content-center mt-2">
                            <img src="https://img.icons8.com/emoji/48/000000/angry-face-emoji--v2.png"/>
                            <img src="https://img.icons8.com/fluent/48/000000/sad.png"/>
                            <img src="https://img.icons8.com/color/48/000000/happy.png"/>
                            <img src="https://img.icons8.com/emoji/48/000000/smiling-face.png"/>
                            <img src="https://img.icons8.com/color/48/000000/lol.png"/>
                        </div>
                        <div class="form-group mt-4">
                            <textarea class="form-control" rows="4" placeholder="Message" name="feedtext"></textarea>
                        </div>
                        <div class="mt-2">
                            <button type="submit" class="btn btn-primary btn-block" style="background-color: #059652"><span style="color: white">Send feedback</span></button>
                        </div>
                        <p class="mt-3">Your responses will be anonymous with the admin</p>
                        <p class ="text-success">${mess}</p>
                        <p class ="text-danger">${mess2}</p>
                    </div>
                </div>
            </div>
        </form>
    </body>
</html>
