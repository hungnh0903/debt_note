<%-- 
    Document   : Home
    Created on : Jan 19, 2024, 12:35:23 AM
    Author     : User
--%>
<%@page import="entity.User_Notification,java.util.Vector,java.sql.ResultSet" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>FeedBack</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link rel="stylesheet" href="https://www.w3schools.com/w3css/4/w3.css">
        <link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Raleway">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
        <link rel="stylesheet" href="./css/bootstrap.css" />
        <link rel="stylesheet" href="./font/css/all.css" />
        <script src="https://code.jquery.com/jquery-3.6.4.min.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.6/dist/umd/popper.min.js"></script>
        <script src="./js/bootstrap.bundle.min.js"></script>
        <link rel="stylesheet" href="./css/styleHome.css">
        <link rel="stylesheet" href="stylemess.css">
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
    </head>
    <body class="w3-light">            
        <div class="modal-dialog modal-lg" role="document">
            <div class="modal-content">
                <div class="modal-body" style="background-color: gainsboro">
                    <div class="row">
                        <div class="col-md-12">
                            <div class="card-group" class="modal-body">
                                <div class="card" style="background-color: yellowgreen">

                                    <div class="card-header">
                                        <div class="pull-left">
                                            <div id="el1"><h3 class="mb-0">FeedBack</h3></div>
                                        </div>
                                        <div class="pull-right">
                                            <a href="HomeControl"><button type="button" class="btn btn-secondary"><b>X</b></button></a>
                                        </div>
                                    </div>

                                    <div class="row">
                                        <div class="card-body">
                                            <table class="w3-table w3-striped w3-bordered w3-border w3-hoverable w3-white">
                                                <thead>
                                                    <tr>
                                                        <th>FeedBackID</th>
                                                        <th>UserID</th>
                                                        <th>CreateAt</th>
                                                        <th>Description</th>
                                                    </tr>
                                                </thead>

                                                <tbody>
                                                    <c:forEach items="${list}" var="o">
                                                        <tr>
                                                            <td>${o.fid}</td>
                                                            <td>${o.uid}</td>
                                                            <td>${o.createdAt}</td>
                                                            <td>${o.description}</td>
                                                        </tr>
                                                    </c:forEach>
                                                </tbody>
                                            </table>
                                            <%
                                                int index = (Integer)request.getAttribute("index");
                                                int preIndex, nextIndex;
                                                int endPage = (Integer)request.getAttribute("endPage");
                                                // Logic để xác định cửa sổ trang hiện tại
                                                int windowSize = 10; // Số trang hiển thị trong một cửa sổ
                                                int windowStart = Math.max(1, index - windowSize / 2);
                                                int windowEnd = Math.min(windowStart + windowSize - 1, endPage);

                                                if (windowEnd - windowStart < windowSize) {
                                                    windowStart = Math.max(1, windowEnd - windowSize + 1);
                                                }

                                                if (index == 0 || index == 1) {
                                                    preIndex = 1;
                                                } else {
                                                    preIndex = index - 1;
                                                }

                                                if (index == endPage) {
                                                    nextIndex = endPage;
                                                } else {
                                                    nextIndex = index + 1;
                                                }
                                            %>
                                        </div>
                                    </div>
                                    <div class="pagination-bottom">
                                        <div class="-pagination">
                                            <ul class="pagination-list">
                                                <li class="page-item">
                                                    <a href="Feedback?service=viewfeedback&index=1" class="page-link">First</a>
                                                </li>
                                                <li class="page-item">
                                                    <a href="Feedback?service=viewfeedback&index=<%=preIndex%>" class="page-link">Previous</a>
                                                </li>

                                                <div class="-center">
                                                    <ul class="pagination-list">
                                                        <% for (int i = windowStart; i <= windowEnd; i++) { %>
                                                        <li class="page-item <%= (i == index) ? "active" : "" %>">
                                                            <a href="Feedback?service=viewfeedback&index=<%=i%>" class="page-link"><%=i%></a>
                                                        </li>
                                                        <% } %>
                                                    </ul>
                                                </div>

                                                <li class="page-item">
                                                    <a href="Feedback?service=viewfeedback&index=<%=nextIndex%>" class="page-link">Next</a>
                                                </li>
                                                <li class="page-item">
                                                    <a href="Feedback?service=viewfeedback&index=${endPage}" class="page-link">Last</a>
                                                </li>
                                            </ul>
                                        </div>
                                    </div>
                                    <!-- Kết thúc phân trang -->

                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
