<%-- 
    Document   : Home
    Created on : Jan 19, 2024, 12:35:23 AM
    Author     : User

--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="entity.User_Notification,java.util.Vector,java.sql.ResultSet" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<!DOCTYPE html>
<html>
    <head>
        <title>TODO supply a title</title>
        <link rel="stylesheet" href="./css/bootstrap.css" />

        <link rel="stylesheet" href="./font/css/all.css" />
        <script src="https://code.jquery.com/jquery-3.6.4.min.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.6/dist/umd/popper.min.js"></script>
        <script src="./js/bootstrap.bundle.min.js"></script>
        <script src="script.js"></script>
        <link rel="stylesheet" href="./css/styleHome.css">
        <link rel="stylesheet" href="stylemess.css">
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            .pagination-bottom {
                margin-top: 20px;
                text-align: center;
            }

            .pagination-list {
                list-style: none;
                padding: 0;
                display: flex;
                align-items: center;
            }

            .page-item {
                margin: 0 5px;
            }

            .page-link {
                text-decoration: none;
                color: black; /* Màu chữ đen */
                padding: 5px 10px;
                border: 1px solid #ccc; /* Viền xám nhạt */
                border-radius: 3px;
            }

            .page-item.active .page-link {
                background-color: #ccc; /* Change to your desired active color */
                border: 1px solid #ccc;
            }

            .page-link:hover {
                background-color: #ccc; /* Màu nền xám nhạt khi di chuột qua */
            }

            .next-page {
                background-color: #ccc; /* Màu nền xám nhạt cho nút Next */
                color: black; /* Màu chữ đen */
            }

        </style>
    </head>
    <body>

        <div id="header">
            <div class="container">
                <div class="row">
                    <div id="logo" class="col-lg-4 col-md-4 col-sm-12">
                        <a href="HomeControl"><img src="./images/logo.jpg" alt="alt"/></a>
                        <h4>Debt Note</h4>
                    </div>

                    <div id="search" class="col-lg-6 col-md-6 col-sm-12">
                        <form action="search" method="get">
                            <input placeholder="Tìm kiếm" type="text" value="${keyword}" name="keyword" style="background-color: #ffffff"/>
                            <button type="submit" name="submit"><i class="fa fa-search"></i></button>
                        </form>
                    </div>

                    <div class="col-lg-2 col-md-2 col-sm-12 user_message">
                        <div id="user" >     

                            <button id="bell" data-toggle="dropdown" aria-expanded="false" ><i style="color: brown" class="fa fa-bell"></i></button>


                            <div id="dropdown-setting" class="dropdown-menu">
                                <div class="dropdown-item dropdown-item1">
                                    <button class="btn-crtnotice" id="form-open"><i class="fa fa-ellipsis-h"  aria-hidden="true" ></i>   
                                    </button>
                                    <p class="p-crtnotice">Tạo thông báo</p>
                                </div>
                                <%
                                ResultSet rs = (ResultSet)request.getAttribute("rs_noti");
                                if (rs != null) {
                                while (rs.next()) {
                                String messageType = rs.getString("messageType");
                                %>
                                <a class="dropdown-item" href="#">
                                    <div class="notification-list">

                                        <div class="notification-list_content">
                                            <div class="notification-list_img">
                                                <img src="https://i.imgur.com/CtAQDCP.jpg">
                                            </div>
                                            <div class="notification-list_detail">
                                                <p><b><%=rs.getString("userName")%></b> reacted to your post</p>
                                                <p class="mess_content"><%=rs.getString("messageContent")%></p>
                                                <p class="text-muted"><small><%=rs.getString("timeSend")%> ago</small></p>
                                            </div>
                                        </div>
                                        <div class="notification-list_feature-img">
                                            <a href="MessControl?service=deleteMess&messID=<%=rs.getString("unoID")%>"><i class="fa fa-trash" aria-hidden="true"></i>
                                            </a>
                                        </div>
                                    </div>
                                </a>
                                <%}}%>

                            </div>

                        </div>
                        <div id="user" >     
                            <button id="box1" data-toggle="dropdown" aria-expanded="false" type="submit" name="submit"><i style="color: brown" class="fas fa-user-circle"></i></button>
                            <div id="dropdown-setting" class="dropdown-menu">
                                <a class="dropdown-item" href="userControlURL?service=updateUser">User: ${sessionScope.user.fullName}</a>
                                <c:if test="${sessionScope.user.isAdmin == 1}">
                                    <a class="dropdown-item" href="admin">Admin Control</a>
                                </c:if>
                                <a class="dropdown-item" href="ForgotPassword?service=changePassword">Change Password</a>
                                <a class="dropdown-item" href="Logout">Logout</a>
                            </div>
                        </div>
                    </div>
                </div>     
            </div> 
        </div>  
        <section class="home">
            <div class="form_container">
                <div class="crt_head">
                    <h2 class="crt_notice">CREATE NOTIFICATION</h2>
                    <i class="fa fa-times form_close"></i>
                </div>
                <!-- Notification From -->
                <div class="form noti_form">
                    <form action="MessControl" method="post">
                        <div class="input_box">
                            <input type="hidden" name="service" value="insertMess">
                            <i class="uil uil-envelope-alt"></i>
                        </div>
                        <div class="input_box">
                            <input type="text" name="messType" placeholder="Message Type" required="">
                            <i class="uil uil-envelope-alt"></i>
                        </div>
                        <div class="input_box">
                            <input type="text" name="messContent" placeholder="Message Content" required="">
                            <i class="uil uil-envelope-alt"></i>
                        </div>
                        <div class="input_box">
                            <input type="text" name="userName" placeholder="Reciever Name" required="">
                            <i class="uil uil-envelope-alt"></i>
                        </div>

                        <button class="send_notice" type="submit" >Send</button>
                    </form>
                </div>
            </div>
        </section>
        <div id="menu">
            <div id="menu-top" class="container">
                <div class="row">
                    <div id="menu-top-left" class="col-lg-8 col-md-8 col-sm-12">
                        <div id="el1"><H3>Danh Sách Người Dùng</H2></div>
                        <div id="el2"><p class="small text-muted m-0">Tổng cộng: ${count} bản ghi</p></div>
                    </div>
                    <div id="menu-top-right" class="col-lg-4 col-md-4 col-sm-12">
                        <a href="DebtController?service=addDebt"><button id="box2"><i class="fas fa-user-plus"></i></button></a>
                    </div>
                </div>
            </div>
            <div id="menu-main" class="container">
                <div class="row">
                    <div class="card-body">
                        <table class="data-table">
                            <thead>
                                <tr>
                                    <th>Tên</th>
                                    <th>Địa chỉ</th>
                                    <th>SĐT</th>
                                    <th>Email</th>
                                    <th>Tổng nợ</th>
                                    <th>Ngày tạo</th>
                                    <th>Hành động</th>
                                </tr>
                                <tr>
                                    <th><input type="text"></th>
                                    <th><input type="text"></th>
                                    <th><input type="text"></th>
                                    <th><input type="text"></th>
                                    <th>
                                        <div>
                                            <input placeholder="Từ" type="text">
                                            <input placeholder="Đến" type="text">
                                        </div>
                                    </th>
                                    <th>
                                        <div>
                                            <input placeholder="Từ" type="text">
                                            <input placeholder="Đến" type="text">
                                        </div>
                                    </th>
                                    <th>
                                        <button type="button" data-toggle="tooltip" title="Bỏ lọc">Bỏ lọc</button>
                                        <button type="button" data-toggle="tooltip" title="Mở rộng"><<</button>
                                    </th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${list}" var="o">
                                    <tr>
                                        <td>${o.partnerName}</td>
                                        <td>${o.partnerAddress}</td>
                                        <td>${o.partnerPhone}</td>
                                        <td>${o.partnerEmail}</td>
                                        <td>${o.totalAmount} VND</td>
                                        <td>${o.createdDate}</td>
                                        <td>
                                            <div>
                                                <button type="button" data-toggle="tooltip" title="Chi tiết" class="btn btn-info">Info</button>
                                                <a href="BillController?service=createBill&deptId=${o.deptId}&partnerName=${o.partnerName}&partnerAddress=${o.partnerAddress}&partnerPhone=${o.partnerPhone}&partnerEmail=${o.partnerEmail}&totalAmount=${o.totalAmount}&createdDate=${o.createdDate}">
                                                    <button type="button" data-toggle="tooltip" title="Thêm phiếu nợ" class="btn btn-outline-success">Add</button></a>
                                                <button type="button" data-toggle="tooltip" title="Sửa" class="btn btn-warning">Edit</button>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <%
                        int index = (Integer)request.getAttribute("index");
                        int preIndex, nextIndex;
                        int endPage = (Integer)request.getAttribute("endPage");
                        // Logic để xác định cửa sổ trang hiện tại
                        int windowSize = 5; // Số trang hiển thị trong một cửa sổ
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
                        
                        <div class="pagination-bottom">
                            <div class="-pagination">
                                <ul class="pagination-list">
                                    <li class="page-item">
                                        <a href="HomeControl?index=1&keyword=${keyword}" class="page-link">First</a>
                                    </li>
                                    <li class="page-item">
                                        <a href="HomeControl?index=<%=preIndex%>&keyword=${keyword}" class="page-link">Previous</a>
                                    </li>

                                    <div class="-center">
                                        <ul class="pagination-list">
                                            <% for (int i = windowStart; i <= windowEnd; i++) { %>
                                            <li class="page-item <%= (i == index) ? "active" : "" %>">
                                                <a href="HomeControl?index=<%=i%>&keyword=${keyword}" class="page-link"><%=i%></a>
                                            </li>
                                            <% } %>
                                        </ul>
                                    </div>

                                    <li class="page-item">
                                        <a href="HomeControl?index=<%=nextIndex%>&keyword=${keyword}" class="page-link">Next</a>
                                    </li>
                                    <li class="page-item">
                                        <a href="HomeControl?index=<%=endPage%>&keyword=${keyword}" class="page-link">Last</a>
                                    </li>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
