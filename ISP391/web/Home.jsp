<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="entity.User_Notification,java.util.Vector,java.sql.ResultSet" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Home</title>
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
        <style>
            html,body,h1,h2,h3,h4,h5 {
                font-family: "Raleway", sans-serif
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
                                    <option value="sortByPartnerNameAsc" ${sortPartnerName == "sortByPartnerNameAsc" ? "selected" : ""}>Sort by name A-Z</option>
                                    <option value="sortByPartnerNameDesc" ${sortPartnerName == "sortByPartnerNameDesc" ? "selected" : ""}>Sort by name Z-A</option>
                                </select>
                            </td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td>
                                <select name="sortTotalAmount" onchange="updateSelectedValues(this)">
                                    <option value="" selected disabled hidden>All</option>
                                    <option value="sortByTotalAmountDesc" ${sortTotalAmount == "sortByTotalAmountDesc" ? "selected" : ""} >Sort by amount decrease</option>
                                    <option value="sortByTotalAmountAsc" ${sortTotalAmount == "sortByTotalAmountAsc" ? "selected" : ""}>Sort by amount increase</option>
                                </select>
                                <span id="selectedPartnerName"></span>
                            </td>
                            <td>
                                <select name="sortCreateDate" onchange="updateSelectedValues(this)">
                                    <option value="" selected disabled hidden>All</option>
                                    <option value="sortByCreateDateDesc"  ${sortCreateDate == "sortByCreateDateDesc" ? "selected" : ""}>Sort by latest creation date</option>
                                    <option value="sortByCreateDateAsc" ${sortCreateDate == "sortByCreateDateAsc" ? "selected" : ""}>Sort by oldest creation date</option>
                                </select>

                            </td>
                            <td>
                                <!-- Nút "Filter" -->
                                <!--<button type="submit" data-toggle="tooltip" title="Filter" class="btn btn-info">Filter</button>-->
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

                            // Hàm cập nhật giá trị của các tùy chọn đã chọn và URL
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

                            // Hàm để khôi phục giá trị của các dropdown từ URL
                            function restoreDropdownValuesFromURL() {
                                var urlParams = new URLSearchParams(window.location.search);
                                for (var key in selectedValues) {
                                    if (selectedValues.hasOwnProperty(key) && urlParams.has(key)) {
                                        var value = urlParams.get(key);
                                        selectedValues[key] = value;
                                        var selectElement = document.querySelector('select[name="' + key + '"]');
                                        if (selectElement) {
                                            // Gán giá trị cho các thẻ <select>
                                            selectElement.value = value;
                                            // Kích hoạt sự kiện change thủ công để cập nhật giá trị
                                            var event = new Event('change');
                                            selectElement.dispatchEvent(event);
                                        }
                                    }
                                }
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

                            // Lắng nghe sự kiện window.onload để khôi phục giá trị của các dropdown khi trang được tải hoàn toàn
                            window.onload = function () {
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
                            };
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

            <!--
                                <div class="w3-panel">
                                    <div class="w3-row-padding" style="margin:0 -16px">
                                        <div class="w3-third">
                                            <h5>Regions</h5>
                                            <img src="/w3images/region.jpg" style="width:100%" alt="Google Regional Map">
                                        </div>
                                        <div class="w3-twothird">
                                            <h5>Feeds</h5>
                                            <table class="w3-table w3-striped w3-white">
                                                <tr>
                                                    <td><i class="fa fa-user w3-text-blue w3-large"></i></td>
                                                    <td>New record, over 90 views.</td>
                                                    <td><i>10 mins</i></td>
                                                </tr>
                                                <tr>
                                                    <td><i class="fa fa-bell w3-text-red w3-large"></i></td>
                                                    <td>Database error.</td>
                                                    <td><i>15 mins</i></td>
                                                </tr>
                                                <tr>
                                                    <td><i class="fa fa-users w3-text-yellow w3-large"></i></td>
                                                    <td>New record, over 40 users.</td>
                                                    <td><i>17 mins</i></td>
                                                </tr>
                                                <tr>
                                                    <td><i class="fa fa-comment w3-text-red w3-large"></i></td>
                                                    <td>New comments.</td>
                                                    <td><i>25 mins</i></td>
                                                </tr>
                                                <tr>
                                                    <td><i class="fa fa-bookmark w3-text-blue w3-large"></i></td>
                                                    <td>Check transactions.</td>
                                                    <td><i>28 mins</i></td>
                                                </tr>
                                                <tr>
                                                    <td><i class="fa fa-laptop w3-text-red w3-large"></i></td>
                                                    <td>CPU overload.</td>
                                                    <td><i>35 mins</i></td>
                                                </tr>
                                                <tr>
                                                    <td><i class="fa fa-share-alt w3-text-green w3-large"></i></td>
                                                    <td>New shares.</td>
                                                    <td><i>39 mins</i></td>
                                                </tr>
                                            </table>
                                        </div>
                                    </div>
                                </div>
            
                                <hr>
                                <div class="w3-container">
                                    <h5>Recent Users</h5>
                                    <ul class="w3-ul w3-card-4 w3-white">
                                        <li class="w3-padding-16">
                                            <img src="/w3images/avatar2.png" class="w3-left w3-circle w3-margin-right" style="width:35px">
                                            <span class="w3-xlarge">Mike</span><br>
                                        </li>
                                        <li class="w3-padding-16">
                                            <img src="/w3images/avatar5.png" class="w3-left w3-circle w3-margin-right" style="width:35px">
                                            <span class="w3-xlarge">Jill</span><br>
                                        </li>
                                        <li class="w3-padding-16">
                                            <img src="/w3images/avatar6.png" class="w3-left w3-circle w3-margin-right" style="width:35px">
                                            <span class="w3-xlarge">Jane</span><br>
                                        </li>
                                    </ul>
                                </div>
                                <hr>
            
                                <div class="w3-container">
                                    <h5>Recent Comments</h5>
                                    <div class="w3-row">
                                        <div class="w3-col m2 text-center">
                                            <img class="w3-circle" src="/w3images/avatar3.png" style="width:96px;height:96px">
                                        </div>
                                        <div class="w3-col m10 w3-container">
                                            <h4>John <span class="w3-opacity w3-medium">Sep 29, 2014, 9:12 PM</span></h4>
                                            <p>Keep up the GREAT work! I am cheering for you!! Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.</p><br>
                                        </div>
                                    </div>
            
                                    <div class="w3-row">
                                        <div class="w3-col m2 text-center">
                                            <img class="w3-circle" src="/w3images/avatar1.png" style="width:96px;height:96px">
                                        </div>
                                        <div class="w3-col m10 w3-container">
                                            <h4>Bo <span class="w3-opacity w3-medium">Sep 28, 2014, 10:15 PM</span></h4>
                                            <p>Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.</p><br>
                                        </div>
                                    </div>
                                </div>
                                <br>
                                <div class="w3-container w3-dark-grey w3-padding-32">
                                    <div class="w3-row">
                                        <div class="w3-container w3-third">
                                            <h5 class="w3-bottombar w3-border-green">Demographic</h5>
                                            <p>Language</p>
                                            <p>Country</p>
                                            <p>City</p>
                                        </div>
                                        <div class="w3-container w3-third">
                                            <h5 class="w3-bottombar w3-border-red">System</h5>
                                            <p>Browser</p>
                                            <p>OS</p>
                                            <p>More</p>
                                        </div>
                                        <div class="w3-container w3-third">
                                            <h5 class="w3-bottombar w3-border-orange">Target</h5>
                                            <p>Users</p>
                                            <p>Active</p>
                                            <p>Geo</p>
                                            <p>Interests</p>
                                        </div>
                                    </div>
                                </div>
            
                                 Footer 
                                <footer class="w3-container w3-padding-16 w3-light-grey">
                                    <h4>FOOTER</h4>
                                    <p>Powered by <a href="https://www.w3schools.com/w3css/default.asp" target="_blank">w3.css</a></p>
                                </footer>
            
                                 End page content 
                            </div>
            
                            <script>
                                // Get the Sidebar
                                var mySidebar = document.getElementById("mySidebar");
            
                                // Get the DIV with overlay effect
                                var overlayBg = document.getElementById("myOverlay");
            
                                // Toggle between showing and hiding the sidebar, and add overlay effect
                                function w3_open() {
                                    if (mySidebar.style.display === 'block') {
                                        mySidebar.style.display = 'none';
                                        overlayBg.style.display = "none";
                                    } else {
                                        mySidebar.style.display = 'block';
                                        overlayBg.style.display = "block";
                                    }
                                }
            
                                // Close the sidebar with the close button
                                function w3_close() {
                                    mySidebar.style.display = "none";
                                    overlayBg.style.display = "none";
                                }
                            </script>-->

    </body>
</html>