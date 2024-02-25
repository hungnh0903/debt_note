<%-- 
    Document   : Home
    Created on : Jan 19, 2024, 12:35:23 AM
    Author     : User
--%>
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
        <link rel="stylesheet" href="./css/styleHome.css">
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
                        <a href="#"><img src="./images/logo.jpg" alt="alt"/></a>
                        <h4>Debt Note</h4>
                    </div>

                    <div id="search" class="col-lg-6 col-md-6 col-sm-12">
                        <input placeholder="Tìm kiếm" type="text" name="search" style="background-color: #ffffff"/>
                        <button type="submit" name="submit"><i class="fa fa-search"></i></button>
                    </div>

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
                                    <th>Id</th>
                                    <th>Tên</th>
                                    <th>Địa chỉ</th>
                                    <th>SĐT</th>
                                    <th>Email</th>
                                    <th>Tổng nợ</th>
                                    <th>Ngày tạo</th>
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
                                        <button type="button" data-toggle="tooltip" title="Bỏ lọc">Bỏ lọc</button>
                                        <button type="button" data-toggle="tooltip" title="Mở rộng"><<</button>
                                    </th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${list}" var="o">
                                    <tr>
                                        <td>${o.deptId}</td>
                                        <td>${o.partnerName}</td>
                                        <td>${o.partnerAddress}</td>
                                        <td>${o.partnerPhone}</td>
                                        <td>${o.partnerEmail}</td>
                                        <td>${o.totalAmount} VND</td>
                                        <td>${o.createdDate}</td>
                                        <td>
                                            <div>
                                                <button type="button" data-toggle="tooltip" title="Chi tiết" class="btn btn-info">Info</button>               
                                                <a href="DebtController?service=createBill&deptId=${o.deptId}
                                                   &partnerName=${o.partnerName}
                                                   &partnerAddress=${o.partnerAddress}
                                                   &partnerPhone=${o.partnerPhone}
                                                   &partnerEmail=${o.partnerEmail}
                                                   &totalAmount=${o.totalAmount}
                                                   &createdDate=${o.createdDate}"><button type="button" data-toggle="tooltip" title="Thêm phiếu nợ" class="btn btn-outline-success">Add</button></a>        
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
                        if (index == 0 || index == 1) {
                            preIndex = 1;
                        } else {
                            preIndex = index - 1;
                        }
                        
                        int endPage = (Integer)request.getAttribute("endPage");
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
                                        <a href="DebtController?index=<%=preIndex%>&service=paging" class="page-link">Previous</a>
                                    </li>

                                    <div class="-center">
                                        <ul class="pagination-list">
                                            <c:forEach begin="1" end="${endPage}" var="i">
                                                <li class="page-item">
                                                    <a href="DebtController?index=${i}&service=paging" class="page-link">${i}</a>
                                                </li>
                                            </c:forEach>
                                        </ul>
                                    </div>

                                    <li class="page-item">
                                        <a href="DebtController?index=<%=nextIndex%>&service=paging" class="page-link">Next</a>
                                    </li>
                                </ul>
                            </div>
                        </div>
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
                                                    <h3 class="mb-0">Create new debt</h3>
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
                                                            <input placeholder="Input number" type="number" class="form-control" id="money" name="amount" min="0" step="100000" oninput="convertToWords()">
                                                            <div id="result">Chữ số sẽ xuất hiện ở đây</div>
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
