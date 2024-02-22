+<%-- 
    Document   : Home
    Created on : Jan 19, 2024, 12:35:23 AM
    Author     : User
---%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="entity.User_Notification,java.util.Vector,java.sql.ResultSet" %>
<!DOCTYPE html>
<html>
    <head>
        <title>TODO supply a title</title>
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
    <body>

        <div id="header">
            <div class="container">
                <div class="row">
                    <div id="logo" class="col-lg-4 col-md-4 col-sm-12">
                        <a href="#"><img src="./images/logo.jpg" alt="alt"/></a>
                        <h4>Sổ Ghi Nợ</h4>
                    </div>

                    <div id="search" class="col-lg-6 col-md-6 col-sm-12">
                        <input placeholder="Tìm kiếm" type="text" name="search" style="background-color: #ffffff"/>
                        <button type="submit" name="submit"><i class="fa fa-search"></i></button>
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
                                ResultSet rs = (ResultSet)request.getAttribute("rs");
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
                                <a class="dropdown-item" href="#">User: ${sessionScope.username.fullName}</a>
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
        <script src="script.js"></script>
        <div id="menu">
            <div id="menu-top" class="container">
                <div class="row">
                    <div id="menu-top-left" class="col-lg-8 col-md-8 col-sm-12">
                        <div id="el1"><H3>Danh Sách Người Dùng</H2></div>
                        <div id="el2"><p class="small text-muted m-0">Tổng cộng: n bản ghi</p></div>
                    </div>
                    <div id="menu-top-right" class="col-lg-4 col-md-4 col-sm-12">
                        <button id="box2"><i class="fas fa-user-plus"></i></button>
                    </div>
                </div>
            </div>

            <div id="menu-main" class="container">
                <div class="row">
                    <div class="card-body">
                        <table class="data-table">
                            <thead>
                                <tr>
                                    <th>Id</th>
                                    <th>Tên</th>
                                    <th>Địa chỉ</th>
                                    <th>SĐT</th>
                                    <th>Email</th>
                                    <th>Tổng nợ</th>
                                    <th>Ngày tạo</th>
                                    <th>Cập nhật</th>
                                    <th>Hành động</th>
                                </tr>
                                <tr>
                                    <th><input placeholder="Từ" type="text"></th>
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
                                <tr>
                                    <td></td>
                                    <td></td>
                                    <td></td>
                                    <td></td>
                                    <td></td>
                                    <td></td>
                                    <td></td>
                                    <td></td>
                                    <td>
                                        <div>
                                            <button type="button" data-toggle="tooltip" title="Chi tiết" class="btn btn-info">Info</button>
                                            <button type="button" data-toggle="tooltip" title="Thêm phiếu nợ" class="btn btn-outline-success">Add</button>
                                            <button type="button" data-toggle="tooltip" title="Sửa" class="btn btn-warning">Edit</button>
                                        </div>
                                    </td>
                                </tr>
                                <!-- Add more rows as needed -->
                            </tbody>
                        </table>

                        <div class="pagination-bottom">
                            <div class="-pagination">
                                <div class="-previous"><button type="button" disabled="" class="-btn">Trước</button></div>
                                <div class="-center">
                                    <span class="-pageInfo">Trang
                                        <div class="-pageJump"><input type="number" value="1"></div> /
                                        <span class="-totalPages">1</span>
                                    </span>
                                    <span class="select-wrap -pageSizeOptions">
                                        <select>
                                            <option value="5">5 Bản ghi</option>
                                            <option value="10">10 Bản ghi</option>
                                            <option value="20">20 Bản ghi</option>
                                            <option value="25">25 Bản ghi</option>
                                            <option value="50">50 Bản ghi</option>
                                            <option value="100">100 Bản ghi</option>
                                        </select>
                                    </span>
                                </div>
                                <div class="-next"><button type="button" disabled="" class="-btn">Sau</button></div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
