<%-- 
    Document   : Home
    Created on : Jan 19, 2024, 12:35:23 AM
    Author     : User
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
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
                    <form action="search" method="get">
                        <div id="search" class="col-lg-6 col-md-6 col-sm-12">
                            <input placeholder="Tìm kiếm" type="text" value="${keyword}" name="keyword" style="background-color: #ffffff"/>
                            <button type="submit" ><i class="fa fa-search"></i></button>
                        </div>
                    </form>

                    <div id="user" class="col-lg-2 col-md-2 col-sm-12">  
                        <a href="url"><i class="fas fa-bell"></i></a>
                        <button id="box1" data-toggle="dropdown" aria-expanded="false" type="submit" name="submit"><i style="color: brown" class="fas fa-user-circle"></i></button>

                        <div id="dropdown-setting" class="dropdown-menu">
                            <a class="dropdown-item" href="#">User: ${sessionScope.user.fullName}</a>
                            <a class="dropdown-item" href="ForgotPassword?service=changePassword&submit=access">Change Password</a>
                            <a class="dropdown-item" href="Logout">Logout</a>
                        </div>
                    </div>
                </div>     
            </div> 
        </div>  

        <div id="menu">
            <div id="menu-top" class="container">
                <div class="row">
                    <div id="menu-top-left" class="col-lg-8 col-md-8 col-sm-12">
                        <div id="el1"><H3>Danh Sách Nợ </H2></div>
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
                            <tbody>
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
                            </thead>

                            <c:forEach items="${debts}" var="de">
                                <tr>
                                    <td>${de.getDeptId()}</td>
                                    <td>${de.getPartnerName()}</td>
                                    <td>${de.getPartnerAddress()}</td>
                                    <td>${de.getPartnerPhone()}</td>
                                    <td>${de.getPartnerEmail()}</td>
                                    <td>
                                        <!--                                        <div>
                                                                                    <input placeholder="Từ" type="text">
                                                                                    <input placeholder="Đến" type="text">
                                                                                </div>-->
                                        ${de.getTotalAmount()}
                                    </td>
                                    <td>
                                        <!--                                        <div>
                                                                                    <input placeholder="Từ" type="text">
                                                                                    <input placeholder="Đến" type="text">
                                                                                </div>-->
                                        ${de.getCreatedDate()}
                                    </td>
                                    <td>
                                        <!--                                        <div>
                                                                                    <input placeholder="Từ" type="text">
                                                                                    <input placeholder="Đến" type="text">
                                                                                </div>-->
                                    </td>
                                    <td>
                                        <!--                                            <button type="button" data-toggle="tooltip" title="Bỏ lọc">Bỏ lọc</button>
                                                                                    <button type="button" data-toggle="tooltip" title="Mở rộng"><<</button>-->
                                    </td>
                                </tr>
                                <!--                            </thead>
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
                                                                </tr>-->
                            </c:forEach>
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
