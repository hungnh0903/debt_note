<%-- 
    Document   : bill
    Created on : Feb 17, 2024, 10:05:25 PM
    Author     : User
--%>
<%@page import="entity.User_Notification,java.util.Vector,java.sql.ResultSet" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>

<html>
    <head>
        <title>TODO supply a title</title>
        <style>
        </style>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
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
                                                    <h3 class="mb-0">Create new debt</h3>
                                                </div>
                                                <div class="pull-right"></div>
                                            </div>

                                            <form action="DebtController" method="post">
                                                <input type="hidden" name="service" value="addDebt">
                                                <div class="card-body">
                                                    <div autocomplete="off">
                                                        
                                                        <div class="form-group mt-1">
                                                            <label class="form-control-placeholder" for="fullName">Debtor User Name</label>
                                                            <label class="form-control-placeholder" for="fullName">(If your debtor also uses this debt note, please enter their username)</label>
                                                            <input name="debtorUserName" type="text" class="form-control">
                                                        </div>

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
                            <button type="button" class="btn btn-secondary" onclick="closePopup()">Close</button></a>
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