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
            /* CSS để làm mờ nền xung quanh modal */
            .overlay {
                position: fixed;
                top: 0;
                left: 0;
                width: 100%;
                height: 100%;
                background: rgba(0, 0, 0, 0.5); /* Màu đen với độ mờ 50% */
                display: flex;
                justify-content: center;
                align-items: center;
                z-index: 1000; /* Đảm bảo modal hiển thị trên tất cả các phần khác */
                backdrop-filter: blur(0px); /* Làm mờ nền */
            }

            /* CSS để hiển thị modal */
            .modal {
                z-index: 1001; /* Đảm bảo modal hiển thị trên mờ nền */
                background-color: ;
                padding: 20px;
                border-radius: 8px;
                box-shadow: 0 0 10px rgba(0, 0, 0, 0.3);
            }

            /* Các style khác cho modal nếu cần */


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
                            <input placeholder="Enter name" type="text" value="${keyword}" name="keyword" style="background-color: #ffffff"/>
                            <input type="hidden" name="searchType" value="name">
                            <button type="submit" ><i class="fa fa-search"></i></button>
                        </form>
                    </div>

                    <div class="col-lg-2 col-md-2 col-sm-12 user_message">
                        <div id="user" >     

                            <button id="bell" data-toggle="dropdown" aria-expanded="false" ><i style="color: brown" class="fa fa-bell"></i></button>


                            <div id="dropdown-setting" class="dropdown-menu">
                                <div class="dropdown-item dropdown-item1">
                                    <button class="btn-crtnotice" id="form-open"><i class="fa fa-ellipsis-h"  aria-hidden="true" ></i>   
                                    </button>
                                    <p class="p-crtnotice">Create notification</p>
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
                                <a class="dropdown-item" href="#">User: ${sessionScope.user.fullName}</a>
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

                    <div id="menu-top-left" class="col-lg-4 col-md-4 col-sm-12">
                        <div id="el1"><h3>List of debtors</h3></div>
                        <div id="el2"><p class="small text-muted m-0">Total: ${count} debtors</p></div>
                        <div style="color: red">${mess1}</div>
                    </div>

                    <div id="menu-top-mid1" class="col-lg-3 col-md-3 col-sm-12"> 

                        <form action="search" method="get" style="">
                            <table>
                                <tr>
                                    <td><input type="number" id="minAmount" name="min" value="${min}" placeholder="Enter min money" required style="width: 160px;"></td>
                                    <td><input type="number" id="maxAmount" name="max" value="${max}" placeholder="Enter max money" required style="width: 160px;"></td>
                                </tr>
                                <tr>
                                    <td colspan="2">
                                        <input type="hidden" name="searchType" value="amount">
                                        <button type="submit" ><i class="fa fa-search"></i></button>
                                    </td>
                                    <td></td>
                                </tr>
                            </table>
                        </form>
                    </div>

                    <div id="menu-top-mid2" class="col-lg-3 col-md-3 col-sm-12">

                        <form action="HomeControl" method="get">
                            <select name="sortBy" onchange="submitForm()" style="height: 36px;">
                                <option value="" selected disabled hidden>Sort by</option>
                                <option value="sortByPartnerNameAsc">Sort by name A-Z</option>
                                <option value="sortByPartnerNameDesc">Sort by name Z-A</option>
                                <option value="sortByTotalAmountDesc">Sort by amount decrease</option>
                                <option value="sortByTotalAmountAsc" >Sort by amount increase</option>
                            </select>
                        </form>
                    </div>
                    <script>
                        function submitForm() {
                            document.getElementById("sortForm").submit();
                        }

                        document.addEventListener("DOMContentLoaded", function () {
                            var selectElement = document.querySelector("select[name='sortBy']");
                            var placeholderOption = selectElement.querySelector("option[disabled]");

                            selectElement.addEventListener("change", function () {
                                var selectedOption = this.options[this.selectedIndex];

                                if (selectedOption.value !== "") {
                                    placeholderOption.textContent = selectedOption.textContent;
                                }
                            });
                        });

                    </script>
                    <div id="menu-top-left" class="col-lg-2 col-md-2 col-sm-12">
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
                                    <th>Name</th>
                                    <th>Address</th>
                                    <th>Phone number</th>
                                    <th>Email</th>
                                    <th>Total amount</th>
                                    <th>Created date</th>
                                    <th>Action</th>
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
                                                <button type="button" data-toggle="tooltip" title="Detail" class="btn btn-info">Info</button>
                                                <a href="BillController?service=createBill&deptId=${o.deptId}&partnerName=${o.partnerName}&partnerAddress=${o.partnerAddress}&partnerPhone=${o.partnerPhone}&partnerEmail=${o.partnerEmail}&totalAmount=${o.totalAmount}&createdDate=${o.createdDate}">
                                                    <button type="button" data-toggle="tooltip" title="Add" class="btn btn-outline-success">Add</button></a>
                                                <button type="button" data-toggle="tooltip" title="Edit" class="btn btn-warning">Edit</button>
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
                        <% String searchType = (String) request.getAttribute("searchType"); %>
                        <% if ("name".equals(searchType) || searchType == null || searchType.isEmpty()) { %>
                        <div class="pagination-bottom">
                            <div class="-pagination">
                                <ul class="pagination-list">
                                    <li class="page-item">
                                        <a href="HomeControl?index=1&keyword=${keyword}&searchType=${searchType}" class="page-link">First</a>
                                    </li>
                                    <li class="page-item">
                                        <a href="HomeControl?index=<%=preIndex%>&keyword=${keyword}&searchType=${searchType}" class="page-link">Previous</a>
                                    </li>

                                    <div class="-center">
                                        <ul class="pagination-list">
                                            <% for (int i = windowStart; i <= windowEnd; i++) { %>
                                            <li class="page-item <%= (i == index) ? "active" : "" %>">
                                                <a href="HomeControl?index=<%=i%>&keyword=${keyword}&searchType=${searchType}" class="page-link"><%=i%></a>
                                            </li>
                                            <% } %>
                                        </ul>
                                    </div>

                                    <li class="page-item">
                                        <a href="HomeControl?index=<%=nextIndex%>&keyword=${keyword}&searchType=${searchType}" class="page-link">Next</a>
                                    </li>
                                    <li class="page-item">
                                        <a href="HomeControl?index=<%=endPage%>&keyword=${keyword}&searchType=${searchType}" class="page-link">Last</a>
                                    </li>
                                </ul>
                            </div>
                        </div>
                        <% } else if ("amount".equals(searchType)) { %>
                        <div class="pagination-bottom">
                            <div class="-pagination">
                                <ul class="pagination-list">
                                    <li class="page-item">
                                        <a href="HomeControl?index=1&min=${min}&max=${max}&searchType=${searchType}" class="page-link">First</a>
                                    </li>
                                    <li class="page-item">
                                        <a href="HomeControl?index=<%=preIndex%>&min=${min}&max=${max}&searchType=${searchType}" class="page-link">Previous</a>
                                    </li>

                                    <div class="-center">
                                        <ul class="pagination-list">
                                            <% for (int i = windowStart; i <= windowEnd; i++) { %>
                                            <li class="page-item <%= (i == index) ? "active" : "" %>">
                                                <a href="HomeControl?index=<%=i%>&min=${min}&max=${max}&searchType=${searchType}" class="page-link"><%=i%></a>
                                            </li>
                                            <% } %>
                                        </ul>
                                    </div>

                                    <li class="page-item">
                                        <a href="HomeControl?index=<%=nextIndex%>&min=${min}&max=${max}&searchType=${searchType}" class="page-link">Next</a>
                                    </li>
                                    <li class="page-item">
                                        <a href="HomeControl?index=<%=endPage%>&min=${min}&max=${max}&searchType=${searchType}" class="page-link">Last</a>
                                    </li>
                                </ul>
                            </div>
                        </div>

                        <% } %>
                    </div>
                </div>
            </div>
        </div>

        <div class="overlay">                    
            <div class="modal show" role="dialog" tabindex="-1" style="display: block;">
                <div class="modal-dialog modal-lg" role="document">
                    <div class="modal-content">
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="card-group">
                                        <div class="card">

                                            <div class="card-header">
                                                <div class="pull-left">
                                                    <h3 class="mb-0">Partner: ${param.partnerName}</h3>
                                                </div>
                                                <div class="pull-right"></div>
                                            </div>

                                            <form action="BillController" method="post">
                                                <input type="hidden" name="service" value="createBill">
                                                <input type="hidden" name="deptId" value="${param.deptId}">
                                                <div class="card-body">
                                                    <div autocomplete="off">

                                                        <div class="form-group mt-1">
                                                            <label class="form-control-placeholder" for="description">Description</label>
                                                            <input name="description" type="text" class="form-control">
                                                        </div>

                                                        <div class="form-group mt-1">
                                                            <label class="form-control-placeholder" for="Status">Status</label>
                                                            <select class="form-control" name="Status" id="Status">
                                                                <option value=1>Borrow</option>
                                                                <option value=0>Pay</option>
                                                            </select>
                                                        </div>

                                                        <div class="form-group mt-1">
                                                            <label class="form-control-placeholder" for="Amount">Amount</label>
                                                            <input placeholder="Input number" type="number" class="form-control" id="money" name="amount" min="1000" step="1" oninput="convertToWords()">
                                                            <div id="result">Amount in works</div>
                                                            <script>
                                                                function convertToWords() {
                                                                    // Lấy giá trị từ input
                                                                    var moneyInput = document.getElementById("money").value;

                                                                    // Chuyển đổi số thành chữ
                                                                    var words = convertNumberToWords(moneyInput);

                                                                    // Hiển thị kết quả bằng chữ
                                                                    document.getElementById("result").innerText = words;
                                                                }

                                                                function convertNumberToWords(number) {
                                                                    var ones = ['', 'Một', 'Hai', 'Ba', 'Bốn', 'Năm', 'Sáu', 'Bảy', 'Tám', 'Chín'];
                                                                    var teens = ['', 'Mười', 'Mười Một', 'Mười Hai', 'Mười Ba', 'Mười Bốn', 'Mười Lăm', 'Mười Sáu', 'Mười Bảy', 'Mười Tám', 'Mười Chín'];
                                                                    var tens = ['', 'Mười', 'Hai Mươi', 'Ba Mươi', 'Bốn Mươi', 'Năm Mươi', 'Sáu Mươi', 'Bảy Mươi', 'Tám Mươi', 'Chín Mươi'];

                                                                    function convertChunkToWords(chunk) {
                                                                        var chunkWords = '';
                                                                        var hundred = Math.floor(chunk / 100);
                                                                        var remainder = chunk % 100;

                                                                        if (hundred > 0) {
                                                                            chunkWords += ones[hundred] + ' Trăm';
                                                                            if (remainder > 0) {
                                                                                chunkWords += ' ';
                                                                            }
                                                                        }

                                                                        if (remainder < 10) {
                                                                            chunkWords += ones[remainder];
                                                                        } else if (remainder < 20) {
                                                                            chunkWords += teens[remainder - 10 + 1];
                                                                        } else {
                                                                            chunkWords += tens[Math.floor(remainder / 10)];
                                                                            if (remainder % 10 > 0) {
                                                                                chunkWords += ' ' + ones[remainder % 10];
                                                                            }
                                                                        }

                                                                        return chunkWords;
                                                                    }

                                                                    var billion = Math.floor(number / 1000000000);
                                                                    var million = Math.floor((number % 1000000000) / 1000000);
                                                                    var thousand = Math.floor((number % 1000000) / 1000);
                                                                    var remainder = number % 1000;

                                                                    var words = '';

                                                                    if (billion > 0) {
                                                                        words += convertChunkToWords(billion) + ' Tỷ';
                                                                        if (million + thousand + remainder > 0) {
                                                                            words += ' ';
                                                                        }
                                                                    }

                                                                    if (million > 0) {
                                                                        words += convertChunkToWords(million) + ' Triệu';
                                                                        if (thousand + remainder > 0) {
                                                                            words += ' ';
                                                                        }
                                                                    }

                                                                    if (thousand > 0) {
                                                                        words += convertChunkToWords(thousand) + ' Nghìn';
                                                                        if (remainder > 0) {
                                                                            words += ' ';
                                                                        }
                                                                    }

                                                                    if (remainder > 0) {
                                                                        words += convertChunkToWords(remainder);
                                                                    }

                                                                    return words.trim();
                                                                }

                                                            </script>
                                                        </div>

                                                        <p class ="text-danger">${mess2}</p>
                                                        <div style="display: flex; justify-content: center; align-items: center;">
                                                            <button type="submit" name="submit" value="add" class="mr-1 btn-white-space btn btn-success">
                                                                <i class="fa fa-plus"></i> Add
                                                            </button>
                                                        </div>
                                                    </div>
                                                </div>
                                            </form>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="modal-footer">
                            <a href="HomeControl"><button type="button" class="btn btn-secondary">Close</button></a>
                        </div>
                    </div>
                </div>
            </div>
        </div>


    </body>
</html>
