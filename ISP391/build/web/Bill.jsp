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
        <title>Bill</title>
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
        <style>
            html,body,h1,h2,h3,h4,h5 {
                font-family: sans-serif
            }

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
    <body class="w3-light-grey">

        <!-- Top container -->
        <div class="w3-bar w3-top w3-black w3-large" style="z-index:4">
            <span class="w3-bar-item w3-right">DEBT NOTE</span>
        </div>

        <!-- Sidebar/menu -->
        <nav class="w3-sidebar w3-collapse w3-white w3-animate-left" style="z-index:3;width:300px;" id="mySidebar">
            <br>
            <div class="w3-container w3-row">
                <div class="w3-col s4">
                    <img src="/w3images/avatar2.png" class="w3-circle w3-margin-right" style="width:46px">

                </div>
                <div class="w3-col s8 w3-bar">
                    <span>Welcome<strong> <br> User: ${sessionScope.user.fullName}</strong></span><br>
                    <button class="w3-bar-item w3-button" data-toggle="dropdown" aria-expanded="false" ><i class="fa fa-envelope"></i></button>
                    <div id="dropdown-setting" class="dropdown-menu">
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

                    <a href="userControlURL?service=updateUser&username=${sessionScope.user.userName}" class="w3-bar-item w3-button"><i class="fa fa-user"></i></a>
                    <a href="ForgotPassword?service=changePassword" class="w3-bar-item w3-button"><i class="fa fa-cog"></i></a>
                </div>
            </div>
            <hr>
            <div class="w3-container">
                <h5><b>OPTIONS</b></h5>
            </div>
            <div class="w3-bar-block">
                <a href="#" class="w3-bar-item w3-button w3-padding-16 w3-hide-large w3-dark-grey w3-hover-black" onclick="w3_close()" title="close menu"><i class="fa fa-remove fa-fw"></i>  Close Menu</a> 
                <c:if test="${sessionScope.user.isAdmin == 1}">
                    <a href="admin" class="w3-bar-item w3-button w3-padding w3-green"><i class="fa fa-users fa-fw"></i>  Admin Control</a>
                </c:if>
                <a href="Feedback.jsp" class="w3-bar-item w3-button w3-padding"><i class="fa fa-eye fa-fw"></i>  Send feedback</a>
                <a href="ForgotPassword?service=changePassword" class="w3-bar-item w3-button w3-padding"><i class="fa fa-cog fa-fw"></i>  Change Password</a>
                <a href="#" class="w3-bar-item w3-button w3-padding"><i class="fa fa-users fa-fw"></i>  Traffic</a>
                <a href="#" class="w3-bar-item w3-button w3-padding"><i class="fa fa-bank fa-fw"></i>  General</a>
                <button class="w3-bar-item w3-button w3-padding" data-toggle="dropdown" aria-expanded="false" type="submit" name="submit"><i class="fa fa-history fa-fw"></i> History</button>
                <div id="dropdown-setting" class="dropdown-menu">
                    <a class="dropdown-item" href="userControlURL?service=updateUser">User: ${sessionScope.user.fullName}</a>
                    <c:if test="${sessionScope.user.isAdmin == 1}">
                        <a class="dropdown-item" href="admin">Admin Control</a>
                    </c:if>
                    <a class="dropdown-item" href="ForgotPassword?service=changePassword">Change Password</a>
                    <a class="dropdown-item" href="Feedback.jsp">Send feedback</a>
                    <a class="dropdown-item" href="Logout">Logout</a>
                </div>
                <br><br>
                <br><br>
                <br><br>
                <a href="Logout" class="w3-bar-item w3-button w3-padding w3-light-grey"><i class="fa fa-bullseye fa-fw"></i>  Logout</a>
                <div/>
        </nav>


        <!-- Overlay effect when opening sidebar on small screens -->
        <div class="w3-overlay w3-hide-large w3-animate-opacity" onclick="w3_close()" style="cursor:pointer" title="close side menu" id="myOverlay"></div>

        <!-- !PAGE CONTENT! -->
        <div class="w3-main" style="margin-left:300px;margin-top:43px;">

            <!-- Header -->
            <header class="w3-container" style="padding-top:22px">
                <h5><b><i class="fa fa-dashboard"></i> My Dashboard</b></h5>
            </header>

            <div class="w3-row-padding w3-margin-bottom">
                <div class="w3-third">
                    <div class="w3-container w3-teal w3-padding-16">
                        <div><h2 style="color: black">List of debtors</h2></div>
                        <div><p>Total: ${count} debtors</p></div>
                    </div>
                </div>
                <div class="w3-third">
                    <div class="w3-container w3-none w3-padding-16">
                        <div id="search">
                            <form action="action"></form>
                            <form action="search" method="get">
                                <table>
                                    <tr>
                                        <td colspan="2"><input placeholder="Enter name" type="text" value="${keyword}" name="keyword" style="background-color: #ffffff"/></td>
                                        <td></td>
                                    </tr>
                                    <tr>
                                        <td colspan="2">
                                            <input type="hidden" name="searchType" value="name">
                                            <button type="submit" ><i class="fa fa-search"></i></button>
                                        </td>
                                        <td></td>
                                    </tr>
                                </table>
                            </form>
                        </div>
                    </div>       
                </div>
                <div class="w3-third">
                    <div class="w3-container w3-none w3-padding-16">
                        <div id="search2"> 
                            <form action="search" method="get" style="">
                                <table>
                                    <tr>
                                        <td><input type="number" id="minAmount" name="min" value="${min}" placeholder="Enter min money" required style="width: 160px; background-color: #ffffff"></td>
                                        <td><input type="number" id="maxAmount" name="max" value="${max}" placeholder="Enter max money" required style="width: 160px; background-color: #ffffff"></td>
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
                    </div>
                </div>
            </div>

            <div id="menu">
                <div id="menu-main" class="w3-container">
                    <h5><div style="color: red">${mess1}</div></h5>
                    <div id="sort">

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
                    <table class="w3-table w3-striped w3-bordered w3-border w3-hoverable w3-white">
                        <thead>
                            <tr>
                                <th>ID</th>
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
                                    <td>${o.debtID}</td>
                                    <td>${o.partnerName}</td>
                                    <td>${o.partnerAddress}</td>
                                    <td>${o.partnerPhone}</td>
                                    <td>${o.partnerEmail}</td>
                                    <td style="color: ${o.totalAmount < 0 ? 'red' : 'green'}">${String.format("%,.0f", o.totalAmount)} VND</td>
                                    <td>${o.createdDate}</td>
                                    <td>
                                        <div>
                                            <a href="BillController?service=HistoryBill&deptId=${o.debtID}&partnerName=${o.partnerName}">
                                                <button type="button" data-toggle="tooltip" title="Detail" class="btn btn-info">History</button></a>
                                            <a href="BillController?service=createBill&deptId=${o.debtID}&partnerName=${o.partnerName}&partnerAddress=${o.partnerAddress}&partnerPhone=${o.partnerPhone}&partnerEmail=${o.partnerEmail}&totalAmount=${o.totalAmount}&createdDate=${o.createdDate}">
                                                <button type="button" data-toggle="tooltip" title="Add" class="btn btn-outline-success">Add</button></a>
                                            <a href="DebtController?service=updateDebt&debtID=${o.debtID}">
                                                <button id="edit" type="button" data-toggle="tooltip" title="Edit" class="btn btn-warning">
                                                    Edit
                                                </button></a>

                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                    <div>
                        <button id="box2">MORE DEBTOR</button>
                        <%@ include file="AddDebt.jsp" %>
                    </div>
                    <br>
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
                                                                <label class="form-control-placeholder" for="Status">Type</label>
                                                                <select class="form-control" name="status" id="status">
                                                                    <option value=1>Debit</option>
                                                                    <option value=0>Credit</option>
                                                                </select>
                                                            </div>

                                                            <div class="form-group mt-1">
                                                                <label class="form-control-placeholder" for="createdDate">Created Date   <p class="small text-muted m-0">(If don't enter, system will select current time)</p></label>
                                                                <input class="form-control" type="date" name="createdDate"> 
                                                            </div>

                                                            <div class="form-group mt-1">
                                                                <label class="form-control-placeholder" for="Amount">Amount</label>
                                                                <input placeholder="Input number" type="number" class="form-control" id="money" name="amount" min="1000" step="1" oninput="convertToWords()">
                                                                <div  id="result" class="small text-muted m-0"></div>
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
                                                            
                                                            <div class="form-group mt-1">
                                                                <label class="form-control-placeholder" for="upload">Upload file</label>
                                                                <input name="file" type="file" class="form-control">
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
