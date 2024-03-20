/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DAOMessage;
import dao.DaoDebt;
import dao.DaoDebt_Details;
import entity.Debtors;
import entity.Debt_Details;
import entity.Users;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet(name = "BillController", urlPatterns = {"/BillController"})
@MultipartConfig(maxFileSize = 16177215)//16mb
public class BillController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DaoDebt daoDebt = new DaoDebt();
        DaoDebt_Details daoDebtD = new DaoDebt_Details();
        DAOMessage daoMess = new DAOMessage();
        String service = request.getParameter("service");
        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");

        if (service.equals("confirmBill")) {
            int detailID = Integer.parseInt(request.getParameter("id"));
            Debt_Details debtDetail = daoDebtD.findDebtDetailByID(detailID);
            Debtors debtorReciver = daoDebt.getDebtor(debtDetail.getDeptId());
            Debtors debtorSender = daoDebt.getDebtorByUserName(debtorReciver.getUid(), debtorReciver.getDebtorID());
            RequestDispatcher dispath = request.getRequestDispatcher("BillController?service=infoBill&debtdetailID="
                    + detailID + "&partnerName= "+debtorSender.getPartnerName()+ "&deptId=" + debtDetail.getDeptId());
            dispath.forward(request, response);
        }

        if (service.equals("infoBill")) {
            // get total page
            int count = daoDebtD.totalDebtDetail(user.getUid());
            int endPage = count / 3;
            if (count % 3 != 0) {
                endPage++;
            }

            ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());

            String partnerName = request.getParameter("partnerName");
            int deptId = Integer.parseInt(request.getParameter("deptId"));
            int deptRepayId = Integer.parseInt(request.getParameter("debtdetailID"));
            Debt_Details dd = daoDebtD.chooseDebt(deptRepayId);
            Debtors debtors = daoDebt.getDebtor(deptId);

            int id = dd.getDeptRepayId();
            String description = dd.getDescription();
            double amount = dd.getAmount();
            int type = dd.getStatus();
            Timestamp createdDate = dd.getCreatedDate();
            String fileName = dd.getFileName();
            int cf = dd.getIsConfirm();
            int debtorID = debtors.getDebtorID();

            request.setAttribute("deptRepayId", id);
            request.setAttribute("description", description);
            request.setAttribute("amount", amount);
            request.setAttribute("type", type);
            request.setAttribute("createdDate", createdDate);

            request.setAttribute("index", 1);
            request.setAttribute("list", list);
            request.setAttribute("debt_detail", dd);
            request.setAttribute("endPage", endPage);
            request.setAttribute("count", count);
            request.setAttribute("partnerName", partnerName);
            request.setAttribute("deptId", deptId);
            request.setAttribute("fileName", fileName);
            request.setAttribute("cf", cf);
            request.setAttribute("debtorID", debtorID);
            RequestDispatcher dispath = request.getRequestDispatcher("InfoBill.jsp");
            dispath.forward(request, response);
        }
        if (service.equals("HistoryBill")) {
            String partnerName = request.getParameter("partnerName");
            int deptId = Integer.parseInt(request.getParameter("deptId"));
            String indexStr = request.getParameter("indexHistory");
            String sortByStatus = request.getParameter("sortByStatus");
            String sortByAmount = request.getParameter("sortByAmount");
            String sortCreateDate = request.getParameter("sortCreateDate");
            ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());
            ArrayList<Debt_Details> listt = new ArrayList<>();
            // Chuyển index từ String sang int, mặc định là 1 nếu không có index được truyền vào
            int indexHistory = 1;
            int countt = 0;
            if (indexStr == null || indexStr.isEmpty()) {
                indexHistory = 1;
            } else {
                indexHistory = Integer.parseInt(indexStr);
            }
            if ((sortByStatus != null && !sortByStatus.isEmpty()) || (sortByAmount != null && !sortByAmount.isEmpty()) || (sortCreateDate != null && !sortCreateDate.isEmpty())) {
                listt = daoDebtD.sortHistoryList(indexHistory, deptId, sortByStatus, sortByAmount, sortCreateDate);
                countt = daoDebtD.totalDebtDetailAfterFilter(deptId, sortByStatus, sortByAmount, sortCreateDate);
            } else {
                listt = daoDebtD.sortHistoryList(indexHistory, deptId, null, null, null);
                countt = daoDebtD.totalDebtDetailAfterFilter(deptId, sortByStatus, sortByAmount, sortCreateDate);
            }

            int endPageHistory = countt / 5;
            if (countt % 5 != 0) {
                endPageHistory++;
            }
            int count = daoDebtD.totalDebtDetail(user.getUid());
            int endPage = count / 5;
            if (count % 5 != 0) {
                endPage++;
            }
            // Đặt các thuộc tính vào request để chuyển đến trang JSP
            request.setAttribute("indexHistory", indexHistory);
            request.setAttribute("index", 1);
            request.setAttribute("list", list);
            request.setAttribute("listt", listt);
            request.setAttribute("endPageHistory", endPageHistory);
            request.setAttribute("endPage", endPage);
            request.setAttribute("countt", countt);
            request.setAttribute("partnerName", partnerName);
            request.setAttribute("deptId", deptId);
            request.setAttribute("sortByStatus", sortByStatus);
            request.setAttribute("sortByAmount", sortByAmount);
            request.setAttribute("sortCreateDate", sortCreateDate);

            // Chuyển hướng đến trang historyBill.jsp để hiển thị kết quả
            RequestDispatcher dispath = request.getRequestDispatcher("HistoryBill.jsp");
            dispath.forward(request, response);
        }
//        if (service.equals("createBill")) {
//            String submit = request.getParameter("submit");
//            if (submit == null) {
//                // get total page
//                int count = daoDebt.totalDebt(user.getUid());
//                int endPage = count / 5;
//                if (count % 5 != 0) {
//                    endPage++;
//                }
//                String partnerName = request.getParameter("partnerName");
//                int deptId = Integer.parseInt(request.getParameter("deptId"));
//                ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());
//                request.setAttribute("index", 1);
//                request.setAttribute("list", list);
//                request.setAttribute("endPage", endPage);
//                request.setAttribute("count", count);
//                request.setAttribute("partnerName", partnerName);
//                request.setAttribute("deptId", deptId);
//                RequestDispatcher dispath = request.getRequestDispatcher("Bill.jsp");
//                dispath.forward(request, response);
//
//            } else {
//                int count = daoDebt.totalDebt(user.getUid());
//                int endPage = count / 5;
//                if (count % 5 != 0) {
//                    endPage++;
//                }
//                String partnerName = request.getParameter("partnerName");
//                int deptId = Integer.parseInt(request.getParameter("deptId"));
//                ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());
//                request.setAttribute("index", 1);
//                request.setAttribute("list", list);
//                request.setAttribute("endPage", endPage);
//                request.setAttribute("count", count);
//                request.setAttribute("partnerName", partnerName);
//                request.setAttribute("deptId", deptId);
//
//                String description = request.getParameter("description");
//                String amountStr = request.getParameter("amount");
//                int status = Integer.parseInt(request.getParameter("status"));
//                String datetimeString = request.getParameter("createdDate");
//
//                if (amountStr == "") {
//                    request.setAttribute("mess2", "Invalid input. Please fill in all required fields.");
//                    request.getRequestDispatcher("Bill.jsp").forward(request, response);
//                    return;
//                }
//
//                Double amount = Double.parseDouble(amountStr);
//
//                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
//                Timestamp createdDate = null;
//                if (datetimeString.equals("")) {
//                    createdDate = new Timestamp(System.currentTimeMillis());
//                } else {
//                    try {
//                        Date parsedDate = dateFormat.parse(datetimeString);
//                        createdDate = new Timestamp(parsedDate.getTime());
//                    } catch (ParseException ex) {
//                        request.setAttribute("mess2", "Sai định dạng time");
//                        request.getRequestDispatcher("Bill.jsp").forward(request, response);
//                        Logger.getLogger(BillController.class.getName()).log(Level.SEVERE, null, ex);
//                    }
//
//                }
//
//                // check debtor ID 
//                Debt_Details debtR = new Debt_Details();
//                if (deptId != 0) {
//                    // upload file
//                    String fileName = null;
//                    String path = null;
//                    Part part = request.getPart("file"); // lấy dữ liệu lên
//
//                    if (part != null) {
//                        String realPath = request.getServletContext().getRealPath("/images");
//                        fileName = Paths.get(part.getSubmittedFileName()).getFileName().toString();
//                        path = realPath + File.separator + fileName;
//                        if (!Files.exists(Paths.get(realPath))) {
//                            Files.createDirectory(Paths.get(realPath));
//                        }
//                        InputStream input = part.getInputStream();
//                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
//                        byte[] buffer = new byte[1024];
//                        int bytesRead;
//                        while ((bytesRead = input.read(buffer)) != -1) {
//                            baos.write(buffer, 0, bytesRead);
//                        }
//                        byte[] fileContent = baos.toByteArray();
//
//                        // Add debt note in debt_detail
//                        debtR = new Debt_Details(0, deptId, amount, description, createdDate, user.getUserName(), 0, null, null, status, 0, fileName, fileContent);
//                    } // Now you can save debtR to the database
//                    else {
//                        // add debt note in debt_detail
//                        debtR = new Debt_Details(0, deptId, amount, description, createdDate, user.getUserName(), 0, null, null, status, 0, null, null);
//                    }
//
//                    // add debt note in debt_detail                
//                    int n = daoDebtD.addDebtRepayment(debtR);
//
//                    //create notification for debtDetail
//                    Debt_Details debtDetail = daoDebtD.selectDebtDetailIdAndDate(debtR.getDeptId(), debtR.getCreatedDate());
//                    if (debtDetail != null) {
//                        daoMess.createNotiForDebtors(debtDetail);
//                        daoMess.createNotiForCreditor(debtDetail);
//                    } else {
//                        System.out.println(" ");
//                    }
//                    RequestDispatcher rd = request.getRequestDispatcher("BillController?service=infoBill&debtdetailID="
//                            + debtDetail.getDeptRepayId() + "&partnerName=&deptId=" + debtDetail.getDeptId());
//                    rd.forward(request, response);
//                } else { // debtorID not exist
//                    // upload file
//                    String fileName = null;
//                    String path = null;
//                    Part part = request.getPart("file"); // lấy dữ liệu lên
//                    if (part != null) {
//                        String realPath = request.getServletContext().getRealPath("/images");
//                        fileName = Paths.get(part.getSubmittedFileName()).getFileName().toString();
//                        path = realPath + File.separator + fileName;
//                        if (!Files.exists(Paths.get(realPath))) {
//                            Files.createDirectory(Paths.get(realPath));
//                        }
//                        InputStream input = part.getInputStream();
//                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
//                        byte[] buffer = new byte[1024];
//                        int bytesRead;
//                        while ((bytesRead = input.read(buffer)) != -1) {
//                            baos.write(buffer, 0, bytesRead);
//                        }
//                        byte[] fileContent = baos.toByteArray();
//
//                        // Add debt note in debt_detail
//                        debtR = new Debt_Details(0, 0, amount, description, createdDate, user.getUserName(), 0, null, null, status, 0, fileName, fileContent);
//                    } // Now you can save debtR to the database
//                    else {
//                        // add debt note in debt_detail
//                        debtR = new Debt_Details(0, 0, amount, description, createdDate, user.getUserName(), 0, null, null, status, 0, null, null);
//                    }
//                }
//
//                // calculate total amount in Debtor
//                if (status == 0) {
//                    amount = amount * -1;
//                }
//                
//                Debtors debtor = daoDebt.getDebtor(deptId);
//                Double newTotalAmount = debtor.getTotalAmount() + amount;
//                int m = daoDebtD.calTotalAmount(deptId, newTotalAmount);
//
//                response.sendRedirect("HomeControl");
//            }
//        }

        if (service.equals("createBill")) {
            String submit = request.getParameter("submit");
            if (submit == null) {
                // get total page
                int count = daoDebt.totalDebt(user.getUid());
                int endPage = count / 5;
                if (count % 5 != 0) {
                    endPage++;
                }
                String partnerName = request.getParameter("partnerName");
                int deptId = Integer.parseInt(request.getParameter("deptId"));
                ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());
                request.setAttribute("index", 1);
                request.setAttribute("list", list);
                request.setAttribute("endPage", endPage);
                request.setAttribute("count", count);
                request.setAttribute("partnerName", partnerName);
                request.setAttribute("deptId", deptId);
                RequestDispatcher dispath = request.getRequestDispatcher("Bill.jsp");
                dispath.forward(request, response);

            } else {
                int count = daoDebt.totalDebt(user.getUid());
                int endPage = count / 5;
                if (count % 5 != 0) {
                    endPage++;
                }
                String partnerName = request.getParameter("partnerName");
                int deptId = Integer.parseInt(request.getParameter("deptId"));
                ArrayList<Debtors> list = daoDebt.pagingDebt(1, user.getUid());
                request.setAttribute("index", 1);
                request.setAttribute("list", list);
                request.setAttribute("endPage", endPage);
                request.setAttribute("count", count);
                request.setAttribute("partnerName", partnerName);
                request.setAttribute("deptId", deptId);

                String description = request.getParameter("description");
                String amountStr = request.getParameter("amount");
                int status = Integer.parseInt(request.getParameter("status"));
                String datetimeString = request.getParameter("createdDate");

                if (amountStr == "") {
                    request.setAttribute("mess2", "Invalid input. Please fill in all required fields.");
                    request.getRequestDispatcher("Bill.jsp").forward(request, response);
                    return;
                }

                Double amount = Double.parseDouble(amountStr);

                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                Timestamp createdDate = null;
                if (datetimeString.equals("") || datetimeString == null) {
                    createdDate = new Timestamp(System.currentTimeMillis());
                } else {
                    try {
                        Date parsedDate = dateFormat.parse(datetimeString);
                        createdDate = new Timestamp(parsedDate.getTime());
                    } catch (ParseException ex) {
                        request.setAttribute("mess2", "Sai định dạng time");
                        request.getRequestDispatcher("Bill.jsp").forward(request, response);
                        Logger.getLogger(BillController.class.getName()).log(Level.SEVERE, null, ex);
                    }

                }

                Debt_Details debtNote = new Debt_Details();
                Debt_Details debtNoteReciever = new Debt_Details();
                Debtors debtor = daoDebt.getDebtor(deptId);
                if (debtor.getDebtorID() == 0) {
                    if (status == 0) {
                        amount = amount * -1;
                    }
                    Double newTotalAmount = debtor.getTotalAmount() + amount;
                    int m = daoDebtD.calTotalAmount(deptId, newTotalAmount);
                    // upload file
                    String fileName = null;
                    String path = null;
                    Part part = request.getPart("file"); // lấy dữ liệu lên
                    Debt_Details debtR = new Debt_Details();
                    if (part != null) {
                        String realPath = request.getServletContext().getRealPath("/images");
                        fileName = Paths.get(part.getSubmittedFileName()).getFileName().toString();
                        path = realPath + File.separator + fileName;
                        if (!Files.exists(Paths.get(realPath))) {
                            Files.createDirectory(Paths.get(realPath));
                        }
                        InputStream input = part.getInputStream();
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = input.read(buffer)) != -1) {
                            baos.write(buffer, 0, bytesRead);
                        }
                        byte[] fileContent = baos.toByteArray();

                        // Add debt note in debt_detail
                        debtR = new Debt_Details(0, deptId, amount, description, createdDate, user.getUserName(), 0, null, null, status, 1, fileName, fileContent);
                    } // Now you can save debtR to the database
                    else {
                        // add debt note in debt_detail
                        debtR = new Debt_Details(0, deptId, amount, description, createdDate, user.getUserName(), 0, null, null, status, 1, null, null);
                    }

                    // add debt note in debt_detail                
                    int n = daoDebtD.addDebtRepayment(debtR);

                    // CREATE BILL FOR USER USE SYSTEM
                } else {
                    // code của trang
                    // upload file
                    String fileName = null;
                    String path = null;
                    Part part = request.getPart("file"); // lấy dữ liệu lên

                    if (part != null) {
                        String realPath = request.getServletContext().getRealPath("/images");
                        fileName = Paths.get(part.getSubmittedFileName()).getFileName().toString();
                        path = realPath + File.separator + fileName;
                        if (!Files.exists(Paths.get(realPath))) {
                            Files.createDirectory(Paths.get(realPath));
                        }
                        InputStream input = part.getInputStream();
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = input.read(buffer)) != -1) {
                            baos.write(buffer, 0, bytesRead);
                        }
                        byte[] fileContent = baos.toByteArray();

                        // Add debt note in debt_detail
                        // create bill in list sender
                        debtNote = new Debt_Details(0, deptId, amount, description, createdDate, user.getUserName(), 0, null, null, status, 0, fileName, fileContent);

                        //create bill in list reciver
                        int statusReciver;
                        if (status == 0) {
                            statusReciver = 1;
                        } else {
                            statusReciver = 0;
                        }
                        Debtors debtorReciver = daoDebt.getDebtorByUserName(debtor.getUid(), debtor.getDebtorID());
                        debtNoteReciever = new Debt_Details(0, debtorReciver.getDebtID(), amount, description, createdDate, user.getUserName(), 0, null, null, statusReciver, 0, fileName, fileContent);
                    } // Now you can save debtR to the database
                    else {
                        // add debt note in debt_detail
                        // create bill in list sender
                        debtNote = new Debt_Details(0, deptId, amount, description, createdDate, user.getUserName(), 0, null, null, status, 0, null, null);
                        //create bill in list reciver
                        int statusReciver;
                        if (status == 0) {
                            statusReciver = 1;
                        } else {
                            statusReciver = 0;
                        }
                        Debtors debtorReciver = daoDebt.getDebtorByUserName(debtor.getUid(), debtor.getDebtorID());
                        debtNoteReciever = new Debt_Details(0, debtorReciver.getDebtID(), amount, description, createdDate, user.getUserName(), 0, null, null, statusReciver, 0, null, null);

                    }
                    // add debt note in debt_detail                
                    int n = daoDebtD.addDebtRepayment(debtNote);
                    int m = daoDebtD.addDebtRepayment(debtNoteReciever);
                    //create notification for debtDetail
                    Debt_Details debtDetail = daoDebtD.selectDebtDetailIdAndDate(debtNote.getDeptId(), debtNote.getCreatedDate());
                    if (debtDetail != null) {
                        daoMess.createNotiForDebtors(debtDetail);
                        daoMess.createNotiForCreditor(debtDetail);
                    } else {
                        System.out.println(" ");
                    }
                    RequestDispatcher rd = request.getRequestDispatcher("BillController?service=infoBill&debtdetailID="
                            + debtDetail.getDeptRepayId() + "&partnerName=&deptId=" + debtDetail.getDeptId());
                    rd.forward(request, response);

                }

//                // add debt note in debt_detail                
//                int n = daoDebtD.addDebtRepayment(debtNote);
//                int m = daoDebtD.addDebtRepayment(debtNoteReciever);
//                //create notification for debtDetail
//                Debt_Details debtDetail = daoDebtD.selectDebtDetailIdAndDate(debtNote.getDeptId(), debtNote.getCreatedDate());
//                if (debtDetail != null) {
//                    daoMess.createNotiForDebtors(debtDetail);
//                    daoMess.createNotiForCreditor(debtDetail);
//                } else {
//                    System.out.println(" ");
//                }
//                RequestDispatcher rd = request.getRequestDispatcher("BillController?service=infoBill&debtdetailID="
//                        + debtDetail.getDeptRepayId() + "&partnerName=&deptId=" + debtDetail.getDeptId());
//                rd.forward(request, response);
                // calculate total amount in Debtor
                response.sendRedirect("HomeControl");
            }
        }

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
