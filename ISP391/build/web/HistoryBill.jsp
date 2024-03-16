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
        <title>History Bill</title>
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
                font-family: "Raleway", sans-serif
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
                <a href="HomeControl"><h5><b><i class="fa fa-dashboard"></i> My Dashboard</b></h5></a>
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
                        <script>
                            function updateKeyword() {
                                // Lấy giá trị từ trường nhập liệu keyword trong form tìm kiếm
                                var keywordValue = document.getElementById("search").querySelector("input[name='keyword']").value;

                                // Cập nhật giá trị của trường ẩn keyword trong form filter
                                document.querySelector("form[name='filterForm'] input[name='keyword']").value = keywordValue;
                            }
                        </script>

                        <!-- Biểu mẫu tìm kiếm -->
                        <div id="search" class="col-lg-6 col-md-6 col-sm-12">
                            <form action="action"></form>
                            <form action="HomeControl" method="get">
                                <input placeholder="Enter name" type="text" value="${keyword}" name="keyword" style="background-color: #ffffff"/>
                                <button type="submit" onclick="updateKeyword()"><i class="fa fa-search"></i></button>
                            </form>
                        </div>
                    </div>       
                </div>

            </div>

            <div id="menu">
                <div id="menu-main" class="w3-container">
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
                        <form name="filterForm" action="HomeControl" method="get">
                            <td></td>
                            <td>
                                <select name="sortPartnerName" onchange="updateSelectedValues(this)">
                                    <option value="" selected disabled hidden>All</option>
                                    <option value="sortByPartnerNameAsc">Sort by name A-Z</option>
                                    <option value="sortByPartnerNameDesc">Sort by name Z-A</option>
                                </select>
                            </td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td>
                                <select name="sortTotalAmount" onchange="updateSelectedValues(this)">
                                    <option value="" selected disabled hidden>All</option>
                                    <option value="sortByTotalAmountDesc">Sort by amount decrease</option>
                                    <option value="sortByTotalAmountAsc">Sort by amount increase</option>
                                </select>
                                <span id="selectedPartnerName"></span>
                            </td>
                            <td>
                                <select name="sortCreateDate" onchange="updateSelectedValues(this)">
                                    <option value="" selected disabled hidden>All</option>
                                    <option value="sortByCreateDateDesc">Sort by latest creation date</option>
                                    <option value="sortByCreateDateAsc">Sort by oldest creation date</option>
                                </select>

                            </td>
                            <td>
                                <!-- Nút "Filter" -->
                                <button type="submit" data-toggle="tooltip" title="Filter" class="btn btn-info">Filter</button>
                                <!-- Thêm nút "Bỏ filter" -->
                                <button type="button" onclick="clearFilter()" class="btn btn-secondary">Clear Filter</button>
                            </td>
                            <!-- Trường ẩn để chứa giá trị keyword -->
                            <input type="hidden" name="keyword" value="${keyword}">
                        </form>

                        <script>
                            var selectedValues = {};
                            var lastSelectedOptions = {}; // Biến để lưu trữ giá trị của tùy chọn gần nhất

                            // Hàm để xóa các tùy chọn đã chọn và gửi biểu mẫu
                            function clearFilter() {
                                document.querySelectorAll('select').forEach(function (select) {
                                    select.value = ''; // Xóa giá trị đã chọn
                                });
                                document.querySelector('form[name="filterForm"]').submit(); // Gửi biểu mẫu
                            }

                            // Hàm cập nhật giá trị của các tùy chọn đã chọn
                            function updateSelectedValues(select) {
                                var paramName = select.getAttribute('name');
                                var selectedValue = select.value;
                                selectedValues[paramName] = selectedValue;

                                // Lưu trữ giá trị của tùy chọn gần nhất
                                lastSelectedOptions[paramName] = selectedValue;

                                // Đặt giá trị của các tùy chọn trước đó về null nếu chọn một tùy chọn mới
                                for (var key in selectedValues) {
                                    if (key !== paramName && selectedValues.hasOwnProperty(key)) {
                                        if (selectedValues[key] === selectedValue) {
                                            selectedValues[key] = '';
                                        }
                                    }
                                }

                                // Cập nhật URL với các tham số mới
                                updateURL();
                            }

                            // Hàm cập nhật URL với các tham số mới
                            function updateURL() {
                                var url = 'HomeControl?';
                                for (var key in selectedValues) {
                                    if (selectedValues.hasOwnProperty(key) && selectedValues[key]) {
                                        url += key + '=' + selectedValues[key] + '&';
                                    }
                                }
                                // Loại bỏ ký tự '&' cuối cùng nếu có
                                url = url.slice(0, -1);
                                // Cập nhật href của form để phản ánh các thay đổi mới trong dropdown
                                document.querySelector('form[name="filterForm"]').setAttribute('action', url);
                            }

                            // Hàm để khôi phục giá trị của các dropdown từ URL
                            function restoreDropdownValuesFromURL() {
                                var urlParams = new URLSearchParams(window.location.search);
                                for (var key in selectedValues) {
                                    if (selectedValues.hasOwnProperty(key) && urlParams.has(key)) {
                                        var value = urlParams.get(key);
                                        selectedValues[key] = value;
                                        var selectElement = document.querySelector('select[name="' + key + '"]');
                                        if (selectElement) {
                                            selectElement.value = value;
                                            // Since setting the value programmatically doesn't trigger the change event,
                                            // we should explicitly call the updateSelectedValues function to update other values
                                            updateSelectedValues(selectElement);
                                        }
                                    }
                                }
                            }


                            // Lắng nghe sự kiện DOMContentLoaded để khôi phục giá trị của các dropdown khi trang được tải
                            document.addEventListener('DOMContentLoaded', function () {
                                // Khôi phục giá trị của các dropdown từ URL
                                restoreDropdownValuesFromURL();

                                // Lắng nghe sự kiện change trên các dropdown và gửi biểu mẫu khi có thay đổi
                                document.querySelectorAll('select').forEach(function (select) {
                                    // Lắng nghe sự kiện change trên các dropdown
                                    select.addEventListener('change', function () {
                                        // Cập nhật giá trị của các dropdown đã chọn
                                        updateSelectedValues(select);
                                        // Gửi biểu mẫu khi có thay đổi trong dropdown
                                        document.querySelector('form[name="filterForm"]').submit();
                                    });
                                });
                            });
                        </script>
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
                                        <a href="BillController?service=createBill&deptId=${o.debtID}&partnerName=${o.partnerName}">
                                            <button type="button" data-toggle="tooltip" title="Add" class="btn btn-outline-success">Add</button></a>
                                        <a href="DebtController?service=updateDebt&debtID=${o.debtID}&index=${index}">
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
                    <div class="pagination-bottom">
                        <div class="-pagination">
                            <ul class="pagination-list">
                                <li class="page-item">
                                    <a href="HomeControl?index=1&keyword=${keyword}&sortPartnerName=${param.sortPartnerName}&sortTotalAmount=${param.sortTotalAmount}&sortCreateDate=${param.sortCreateDate}" class="page-link">First</a>
                                </li>
                                <li class="page-item">
                                    <a href="HomeControl?index=<%=preIndex%>&keyword=${keyword}&sortPartnerName=${param.sortPartnerName}&sortTotalAmount=${param.sortTotalAmount}&sortCreateDate=${param.sortCreateDate}" class="page-link">Previous</a>
                                </li>

                                <div class="-center">
                                    <ul class="pagination-list">
                                        <% for (int i = windowStart; i <= windowEnd; i++) { %>
                                        <li class="page-item <%= (i == index) ? "active" : "" %>">
                                            <a href="HomeControl?index=<%=i%>&keyword=${keyword}&sortPartnerName=${param.sortPartnerName}&sortTotalAmount=${param.sortTotalAmount}&sortCreateDate=${param.sortCreateDate}" class="page-link"><%=i%></a>
                                        </li>
                                        <% } %>
                                    </ul>
                                </div>

                                <li class="page-item">
                                    <a href="HomeControl?index=<%=nextIndex%>&keyword=${keyword}&sortPartnerName=${param.sortPartnerName}&sortTotalAmount=${param.sortTotalAmount}&sortCreateDate=${param.sortCreateDate}" class="page-link">Next</a>
                                </li>
                                <li class="page-item">
                                    <a href="HomeControl?index=<%=endPage%>&keyword=${keyword}&sortPartnerName=${param.sortPartnerName}&sortTotalAmount=${param.sortTotalAmount}&sortCreateDate=${param.sortCreateDate}" class="page-link">Last</a>
                                </li>
                            </ul>
                        </div>
                    </div>

                </div>
            </div>
            <!--            <script>
                            document.addEventListener("DOMContentLoaded", function () {
                                var addButton = document.getElementById("box2");
                                var popup = document.getElementById("popup");
                                var messDebt = "<%=(String) request.getAttribute("messDebt") %>";
                                var name = "<%=(String) request.getAttribute("name") %>";
                                addButton.addEventListener("click", function () {
                                    // Hiển thị pop-up
                                    popup.style.display = "flex";
                                });
            
                                if (messDebt !== "" || name !== "") {
                                    // Display the popup
                                    popup.style.display = "flex";
                                }
                                ;
            
                            });
                        </script>-->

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
                                                        <div id="el1"><h3 class="mb-0">Partner: ${partnerName}</h3></div>
                                                        <div id="el2"><p class="small text-muted m-0">Total: ${countt}</p></div>

                                                    </div>
                                                    <div class="pull-right">
                                                        <a href="BillController?service=createBill&deptId=${deptId}&partnerName=${partnerName}">
                                                            <button type="button" data-toggle="tooltip" title="Add" class="btn btn-outline-success">Add</button></a>
                                                    </div>
                                                </div>

                                                <div class="row">
                                                    <div class="card-body">
                                                        <table class="w3-table w3-striped w3-bordered w3-border w3-hoverable w3-white">
                                                            <thead>
                                                                <tr>
                                                                    <th>ID</th>
                                                                    <th>Type</th>
                                                                    <th>Amount</th>
                                                                    <th>Created Date</th>
                                                                    <th>Description</th>
                                                                    <th>Action</th>
                                                                </tr>
                                                            </thead>
                                                            <tbody>
                                                            <form name="historyFilterForm" action="BillController" method="get">
                                                                <input type="hidden" name="service" value="HistoryBill">
                                                                <input type="hidden" name="deptId" value="${deptId}">
                                                                <input type="hidden" name="partnerName" value="${partnerName}">
                                                                <tr>
                                                                    <td></td>
                                                                    <td><select name="sortByStatus">
                                                                            <option value="" selected disabled hidden>All</option>
                                                                            <option value="Debit" ${sortByStatus == "Debit" ? "selected" : ""}>Debit</option>
                                                                            <option value="Credit" ${sortByStatus == "Credit" ? "selected" : ""}>Credit</option>
                                                                        </select></td>
                                                                    <td><select name="sortByAmount">
                                                                            <option value="" selected disabled hidden>All</option>
                                                                            <option value="sortByAmountDesc" ${sortByAmount == "sortByAmountDesc" ? "selected" : ""}>Decrease</option>
                                                                            <option value="sortByAmountAsc" ${sortByAmount == "sortByAmountAsc" ? "selected" : ""}>Increase</option>
                                                                        </select></td>
                                                                    <td><select name="sortCreateDate" onchange="updateSelectedValues(this)">
                                                                            <option value="" selected disabled hidden>All</option>
                                                                            <option value="sortByCreateDateDesc" ${sortCreateDate == "sortByCreateDateDesc" ? "selected" : ""}>Latest creation date</option>
                                                                            <option value="sortByCreateDateAsc" ${sortCreateDate == "sortByCreateDateAsc" ? "selected" : ""}>Oldest creation date</option>
                                                                        </select></td>
                                                                    <td></td>
                                                                    <td>
                                                                        <button type="button" onclick="clearFilter()" class="btn btn-secondary">Clear Filter</button></td>
                                                                </tr>
                                                            </form>

                                                            <script>
                                                                var selectedValues = {};
                                                                var lastSelectedOptions = {};

                                                                function clearFilter() {
                                                                    document.querySelectorAll('select').forEach(function (select) {
                                                                        select.value = '';
                                                                    });
                                                                    document.querySelector('form[name="historyFilterForm"]').submit();
                                                                }

                                                                function updateSelectedValues(select) {
                                                                    var paramName = select.getAttribute('name');
                                                                    var selectedValue = select.value;
                                                                    selectedValues[paramName] = selectedValue;

                                                                    lastSelectedOptions[paramName] = selectedValue;

                                                                    for (var key in selectedValues) {
                                                                        if (key !== paramName && selectedValues.hasOwnProperty(key)) {
                                                                            if (selectedValues[key] === selectedValue) {
                                                                                selectedValues[key] = '';
                                                                            }
                                                                        }
                                                                    }

                                                                    updateURL();
                                                                }

                                                                function updateURL() {
                                                                    var url = 'BillController?';
                                                                    for (var key in selectedValues) {
                                                                        if (selectedValues.hasOwnProperty(key) && selectedValues[key]) {
                                                                            url += key + '=' + selectedValues[key] + '&';
                                                                        }
                                                                    }
                                                                    url = url.slice(0, -1);
                                                                    document.querySelector('form[name="historyFilterForm"]').setAttribute('action', url);
                                                                }

                                                                function restoreDropdownValuesFromURL() {
                                                                    var urlParams = new URLSearchParams(window.location.search);
                                                                    for (var key in selectedValues) {
                                                                        if (selectedValues.hasOwnProperty(key) && urlParams.has(key)) {
                                                                            var value = urlParams.get(key);
                                                                            selectedValues[key] = value;
                                                                            var selectElement = document.querySelector('select[name="' + key + '"]');
                                                                            if (selectElement) {
                                                                                // Remove all options except the last one
                                                                                for (var i = selectElement.options.length - 1; i >= 0; i--) {
                                                                                    if (selectElement.options[i].value === value) {
                                                                                        selectElement.selectedIndex = i;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                updateSelectedValues(selectElement);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                document.addEventListener('DOMContentLoaded', function () {
                                                                    restoreDropdownValuesFromURL();

                                                                    document.querySelectorAll('select').forEach(function (select) {
                                                                        select.addEventListener('change', function () {
                                                                            updateSelectedValues(select);
                                                                            document.querySelector('form[name="historyFilterForm"]').submit();
                                                                        });
                                                                    });
                                                                });
                                                            </script>

                                                            <c:forEach items="${listt}" var="o">

                                                                <tr>
                                                                    <td>${o.deptRepayId}</td>
                                                                    <td>${o.status == 1 ? "Debit" : "Credit"}</td>
                                                                    <td>${String.format("%,.0f", o.amount)} VND</td>
                                                                    <td>${o.createdDate}</td>
                                                                    <td>${o.description}</td>
                                                                    <td>
                                                                        <div>
                                                                            <a href="BillController?service=infoBill&debtdetailID=${o.deptRepayId}&partnerName=${partnerName}&deptId=${param.deptId}">
                                                                                <button type="button" data-toggle="tooltip" title="Detail" class="btn btn-info">Info</button>
                                                                            </a>
                                                                        </div>
                                                                    </td>
                                                                </tr>
                                                            </c:forEach>
                                                            </tbody>
                                                        </table>

                                                        <!-- Phân trang -->
                                                        <%
                                                            int indexHistory = (Integer)request.getAttribute("indexHistory");
                                                            int preIndexHistory, nextIndexHistory;
                                                            int endPageHistory = (Integer)request.getAttribute("endPageHistory");
                                                            // Logic để xác định cửa sổ trang hiện tại
                                                            int windowSizeHistory = 5; // Số trang hiển thị trong một cửa sổ
                                                            int windowStartHistory = Math.max(1, indexHistory - windowSizeHistory / 2);
                                                            int windowEndHistory = Math.min(windowStartHistory + windowSizeHistory - 1, endPageHistory);

                                                            if (windowEndHistory - windowStartHistory < windowSizeHistory) {
                                                                windowStartHistory = Math.max(1, windowEndHistory - windowSizeHistory + 1);
                                                            }

                                                            if (indexHistory == 0 || indexHistory == 1) {
                                                                preIndexHistory = 1;
                                                            } else {
                                                                preIndexHistory = indexHistory - 1;
                                                            }

                                                            if (indexHistory == endPageHistory) {
                                                                nextIndexHistory = endPageHistory;
                                                            } else {
                                                                nextIndexHistory = indexHistory + 1;
                                                            }
                                                        %>
                                                        <div class="pagination-bottom">
                                                            <div class="-pagination">
                                                                <ul class="pagination-list">
                                                                    <li class="page-item">
                                                                        <a href="BillController?service=HistoryBill&deptId=${deptId}&partnerName=${partnerName}&indexHistory=1&sortByStatus=${param.sortByStatus}&sortByAmount=${param.sortByAmount}&sortCreateDate=${param.sortCreateDate}" class="page-link">First</a>
                                                                    </li>
                                                                    <li class="page-item">
                                                                        <a href="BillController?service=HistoryBill&deptId=${deptId}&partnerName=${partnerName}&indexHistory=${preIndexHistory}&sortByStatus=${param.sortByStatus}&sortByAmount=${param.sortByAmount}&sortCreateDate=${param.sortCreateDate}" class="page-link">Previous</a>
                                                                    </li>

                                                                    <div class="-center">
                                                                        <ul class="pagination-list">
                                                                            <% for (int i = windowStartHistory; i <= windowEndHistory; i++) { %>
                                                                            <li class="page-item <%= (i == indexHistory) ? "active" : "" %>">
                                                                                <a href="BillController?service=HistoryBill&deptId=${deptId}&partnerName=${partnerName}&indexHistory=<%=i%>&sortByStatus=${param.sortByStatus}&sortByAmount=${param.sortByAmount}&sortCreateDate=${param.sortCreateDate}" class="page-link"><%=i%></a>
                                                                            </li>
                                                                            <% } %>
                                                                        </ul>
                                                                    </div>

                                                                    <li class="page-item">
                                                                        <a href="BillController?service=HistoryBill&deptId=${deptId}&partnerName=${partnerName}&indexHistory=${nextIndexHistory}&sortByStatus=${param.sortByStatus}&sortByAmount=${param.sortByAmount}&sortCreateDate=${param.sortCreateDate}" class="page-link">Next</a>
                                                                    </li>
                                                                    <li class="page-item">
                                                                        <a href="BillController?service=HistoryBill&deptId=${deptId}&partnerName=${partnerName}&indexHistory=${endPageHistory}&sortByStatus=${param.sortByStatus}&sortByAmount=${param.sortByAmount}&sortCreateDate=${param.sortCreateDate}" class="page-link">Last</a>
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
                            <div class="modal-footer">
                                <a href="HomeControl"><button type="button" class="btn btn-secondary">Close</button></a>
                            </div>


                        </div>
                    </div>
                </div>
            </div>
    </body>
</html>