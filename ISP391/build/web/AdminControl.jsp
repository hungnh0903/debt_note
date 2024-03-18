<%-- 
    Document   : ManagerProduct
    Created on : Dec 28, 2020, 5:19:02 PM
    Author     : trinh
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Bootstrap CRUD Data Table for Database with Modal Form</title>
        <link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Roboto|Varela+Round">
        <link rel="stylesheet" href="https://fonts.googleapis.com/icon?family=Material+Icons">
        <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">
        <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/1.12.4/jquery.min.js"></script>
        <script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
        <link href="css/search.css" rel="stylesheet" type="text/css"/>
        <script src="https://code.jquery.com/jquery-3.6.4.min.js"></script>
        <style>

            img{
                width: 200px;
                height: 120px;
            }

            #search{
                float: left;
                padding-left: 170px;
            }

            #search input{
                width: 330px;
                height: 40px;
                color: #495057;
                padding-left: 20px;
                margin-top: 9px;
                border: none;
                border-radius: 10px 0px 0px 10px;
                background: #f5f5f5;
            }

            #search button{
                width: 70px;
                height: 40px;
                font-size: 22px;
                padding-left: 15px;
                padding-right: 15px;
                margin-top: 9px;
                background: whitesmoke;
                border: none;
                border-radius: 0px 10px 10px 0px;
            }

            #homebut{
                float: right;
                padding-right: 50px;
            }
        </style>
    <body>
        <div class="container">
            <div class="table-wrapper">
                <div class="table-title" style="width: auto; height: auto" >
                    <div class="home-button">                        
                    </div>
                    <div class="row">                        
                        <div class="col-sm-3" style=" margin-top: 10px;">
                            <h2><b>Admin Control</b></h2>
                        </div>
                        <div class="col-sm-8 search-container">
                            <form action="SearchAdmin" method="post" class="form-inline my-2 my-lg-0">
                                <div id="search" class="col-lg-6 col-md-6 col-sm-12">
                                    <table>
                                        <td><input value="${keep}" placeholder="SEARCH" type="text" name="search" style="background-color: #ffffff"/></td>
                                        <td><button type="submit" name="submit" style="background-color: grey"><i style="color: white" class="fa fa-search"></i></button></td>
                                    </table>


                                </div>
                            </form>
                        </div>
                        <div id="homebut" class="home-button">
                            <a href="HomeControl" title="Home" >
                                <i style="color: white" class="fa fa-home"></i>
                            </a>
                        </div>
                    </div>
                </div>
                <table class="table table-striped table-hover">
                    <thead>
                        <tr>

                            <th>ID</th>
                            <th>Full Name</th>
                            <th>User Name</th>
                            <th>Address</th>
                            <th>Phone</th>
                            <th>Email</th>
                            <th>isAdmin</th>
                            <th>createdDate</th>
                            <th>updateAt</th>
                            <th>createBy</th>
                            <th>isBanned</th>
                            <th>Banned At</th>
                            <th>Banned By</th>
                            <th>Action</th>

                    </thead>
                    </tr>
                    <tbody>
                        <tr>
                            <c:forEach items="${show}" var="o">
                                <c:if test="${o.userName != sessionScope.user.userName}">
                                <tr >
                                    <td>${o.uid}</td>      
                                    <td>${o.fullName}</td>  
                                    <td>${o.userName}</td>  
                                    <td>${o.address}</td>      
                                    <td>${o.phone}</td>  
                                    <td>${o.email}</td>  
                                    <td>${o.isAdmin == 1 ? 'Yes' : 'No'}</td>
                                    <td>${o.createdDate}</td>  
                                    <td>${o.updateAt}</td>
                                    <td>${o.createBy}</td>
                                    <td>${o.isDelete == 1 ? 'Yes' : 'No'}</td>
                                    <td>${o.deleteAt}</td>
                                    <td>${o.deleteBy}</td>

                                    <td>
                                        <c:if test="${o.isDelete == 0}">
                                            <a href="#editEmployeeModal" class="edit" data-toggle="modal"
                                               data-user-id="${o.uid}" data-fullname="${o.fullName}" data-username="${o.userName}"
                                               data-address="${o.address}" data-phone="${o.phone}"
                                               data-is-admin="${o.isAdmin}">
                                                <i class="material-icons" data-toggle="tooltip" title="Edit">&#xE254;</i>
                                            </a>
                                        </c:if>
                                        <c:if test="${o.isDelete == 0}">
                                            <a href="#deleteConfirm" class="delete" data-toggle="modal" data-username="${o.userName}"><i class="material-icons" data-toggle="tooltip" title="Delete">&#xE872;</i></a>
                                        </c:if>                     

                                        <c:if test="${o.isDelete == 1}">
                                            <a href="#reviveConfirmation" class="revive" data-toggle="modal" data-username="${o.userName}"><i class="material-icons" data-toggle="tooltip" title="Refresh">&#xE5D5;</i></a>
                                        </c:if>
                                    </td>   
                                </tr>
                            </c:if>
                        </c:forEach>

                        </tr>    
                    </tbody>
                </table>    


            </div>
        </div>

        <script src="js/manager.js" type="text/javascript"></script>


        <div id="editEmployeeModal" class="modal fade">
            <div class="modal-dialog">
                <div class="modal-content">
                    <form action="edit" method="post">

                        <div class="modal-header">						
                            <h4 class="modal-title">Edit Profile</h4>
                            <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        </div>
                        <div class="modal-body">

                            <div class="form-group">
                                <label>User id</label>
                                <input type="text" name="user_id" id="user_id" value ="user_id" readonly required>
                            </div>
                            <div class="form-group">
                                <label>Full Name</label>
                                <input name="fullname" type="text" class="form-control" required>
                            </div>
                            <div class="form-group">
                                <label>User Name</label>
                                <input type="text" name="userName" id="userName" value ="userName"  readonly required>
                            </div>
                            <div class="form-group">
                                <label>Address</label>
                                <input name="address" class="form-control"  required>
                            </div>
                            <div class="form-group">
                                <label>Phone Number</label>
                                <input name="phone" type="text" class="form-control"  required>
                            </div>
                            <div class="form-group">
                                <label>isAdmin</label>
                                <div class="switch-container">
                                    <input type="checkbox" name="isAdmin" class="switch-checkbox" id="isAdminCheckbox" >
                                    <label for="isAdminCheckbox" class="switch-label">
                                        <span class="switch-slider"></span>
                                    </label>
                                </div>
                            </div>

                        </div>
                        <div class="modal-footer">
                            <input type="button" class="btn btn-default" data-dismiss="modal" value="Cancel">
                            <input type="submit" class="btn btn-info" value="Save">
                        </div>
                    </form>

                </div>
            </div>                    
        </div>

        <script>
            $(document).ready(function () {
                $('.edit').on('click', function () {
                    // Lấy thông tin từ thuộc tính data-*
                    var userId = $(this).data('user-id');
                    var fullname = $(this).data('fullname');
                    var username = $(this).data('username');
                    var address = $(this).data('address');
                    var phone = $(this).data('phone');
                    var isAdmin = $(this).data('is-admin');

                    // Đặt giá trị cho các trường trong modal
                    $('#user_id').val(userId);
                    $('input[name="fullname"]').val(fullname);
                    $('#userName').val(username);
                    $('input[name="address"]').val(address);
                    $('input[name="phone"]').val(phone);
                    if (isAdmin === 1) {
                        $('#isAdminCheckbox').prop('checked', true);
                    } else {
                        $('#isAdminCheckbox').prop('checked', false);
                    }

                    // Hiển thị modal
                    $('#editEmployeeModal').modal('show');
                });
            });
        </script>
        <script>
            $(document).ready(function () {
                $('.switch-checkbox').change(function () {
                    var isChecked = $(this).prop('checked');
                    $('input[name="isAdmin"]').val(isChecked ? 1 : 0);
                });
            });
        </script>

        <div id="deleteConfirm" class="modal fade">
            <div class="modal-dialog">
                <div class="modal-content">
                    <form action="delete" method="post">
                        <input type="hidden" name="userName" readonly>                    
                        <div class="modal-header">						
                            <h4 class="modal-title">Ban Confirmation</h4>
                            <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        </div>
                        <div class="modal-body">					
                            <p>Are you sure you want to ban this account?</p>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-default" data-dismiss="modal">Cancel</button>
                            <button type="submit" class="btn btn-danger" >Ban</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>


        <script>
            $(document).ready(function () {
                $('.delete').on('click', function () {
                    var username = $(this).data('username');
                    $('input[name="userName"]').val(username);
                    $('#DeleteConfirm').modal('show');
                });
            });
        </script>

        <div id="reviveConfirmation" class="modal fade">
            <div class="modal-dialog">
                <div class="modal-content">
                    <form action="revive" method="post">
                        <input type="hidden" name="userName" readonly>                    
                        <div class="modal-header">						
                            <h4 class="modal-title">Revive Confirmation</h4>
                            <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        </div>
                        <div class="modal-body">					
                            <p>Are you sure you want to revive this account?</p>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-default" data-dismiss="modal">Cancel</button>
                            <button type="submit" class="btn btn-success" >Revive</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>


        <script>
            $(document).ready(function () {
                $('.revive').on('click', function () {
                    var username = $(this).data('username');
                    $('input[name="userName"]').val(username);
                    $('#reviveConfirmation').modal('show');
                });
            });
        </script>

    </body>
</html>