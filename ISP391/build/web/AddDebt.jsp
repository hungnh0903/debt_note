<%-- 
    Document   : bill
    Created on : Feb 17, 2024, 10:05:25 PM
    Author     : User
--%>
<%@page import="entity.Users,java.util.ArrayList,java.sql.ResultSet" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>

<html>
    <head>
        <title>Add Debtor</title>
        <style>
        </style>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            .search-form {
                display: flex;
                justify-content: center;
                align-items: center;
                margin: 0 auto;
                border: #000;
            }

            #searchh input{
                width: 330px;
                height: 40px;
                padding-left: 20px;
                margin-top: 9px;
                border: none;
                border-radius: 10px 0px 0px 10px;
                background: #f5f5f5;
            }

            #searchh button{
                width: 70px;
                height: 40px;
                font-size: 22px;
                color: #FFF;
                padding-left: 15px;
                padding-right: 15px;
                margin-top: 9px;
                background: green;
                border: none;
                border-radius: 0px 10px 10px 0px;
                float: left;
            }

        </style>

    </head>

    <body>
        <div id="popup" class="overlay">                    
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
                                                    <h3 class="mb-0">Create new debtor</h3>
                                                </div>
                                                <div class="pull-right"></div>
                                            </div>

                                            <div id="searchh" class="search-form">
                                                <form action="DebtController" method="get">
                                                    <table>
                                                        <tr>
                                                            <td><input placeholder="Enter username" type="text" name="name" value="${name}" style="background-color: gainsboro"></td>
                                                            <td><button type="submit" name="service" value="searchDebtor"><i class="fa fa-search"></i></button></td>
                                                        </tr>
                                                    </table>
                                                </form>
                                            </div>
                                            <% ArrayList<Users> listDebtor = (ArrayList) request.getAttribute("listDebtor");
                                               if (listDebtor != null && !listDebtor.isEmpty()){
                                            %>
                                            <table class="data-table">
                                                <thead>
                                                    <tr>
                                                        <th>User Name</th>
                                                        <th>Name</th>
                                                        <th>Address</th>
                                                        <th>Phone number</th>
                                                        <th>Email</th>
                                                        <th>Action</th>
                                                    </tr>
                                                </thead>

                                                <tbody>
                                                    <c:forEach items="${listDebtor}" var="o">
                                                        <tr>
                                                            <td>${o.userName}</td>
                                                            <td>${o.fullName}</td>
                                                            <td>${o.address}</td>
                                                            <td>${o.phone}</td>
                                                            <td>${o.email}</td>
                                                            <td>
                                                                <div>
                                                                    <a href="DebtController?service=addDebt&debtorUserID=${o.uid}">
                                                                        <button type="button" data-toggle="tooltip" title="Choose" class="btn btn-outline-success">Add</button></a>
                                                                </div>
                                                            </td>
                                                        </tr>
                                                    </c:forEach>
                                                </tbody>
                                            </table>
                                            <%}%>
                                            <form action="DebtController" method="post">
                                                <input type="hidden" name="service" value="addDebt">
                                                <div class="card-body">
                                                    <div autocomplete="off">

                                                        <div class="form-group mt-1">
                                                            <label class="form-control-placeholder" for="fullName">Debtor Name</label>
                                                            <input name="partName" type="text" class="form-control" required>
                                                        </div>

                                                        <div class="form-group mt-1">
                                                            <label class="form-control-placeholder" for="address">Address</label>
                                                            <input name="address" type="text" class="form-control">
                                                        </div>

                                                        <div class="form-group mt-1">
                                                            <label class="form-control-placeholder" for="email">Email</label>
                                                            <input name="email" type="text" class="form-control">
                                                        </div>

                                                        <div class="form-group mt-1">
                                                            <label class="form-control-placeholder" for="address">Phone</label>
                                                            <input name="phone" type="text" class="form-control">
                                                        </div>

                                                        <div class="form-group mt-1">
                                                            <label class="form-control-placeholder" for="Amount">Amount</label>
                                                            <input name="amount" type="number" class="form-control" value="0" readonly="">
                                                        </div>

                                                        <div class="form-group mt-1">
                                                            <label class="form-control-placeholder" for="description">Description</label>
                                                            <input name="description" type="text" class="form-control">
                                                        </div>
                                                        <p class ="text-danger">${messDebt}</p>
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
                            <a href="HomeControl?index=${index}"><button type="button" class="btn btn-secondary">Close</button></a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <script>
            function closePopup() {
                // Find the popup element and hide it
                var popup = document.getElementById("popup");
                if (popup) {
                    popup.style.display = "none";
                }
            }
        </script>
    </body>
</html>