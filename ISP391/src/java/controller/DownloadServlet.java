/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DaoDebt_Details;
import entity.Debt_Details;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.SQLException;

/**
 *
 * @author QUYNH TRANG
 */
@WebServlet(name = "DownloadServlet", urlPatterns = {"/DownloadServlet"})
public class DownloadServlet extends HttpServlet {

    public static int BUFFER_SIZE = 1024 * 100;
    public static final String UPLOAD_DIR = "/images";
    public static String fileName = null;
    public static DaoDebt_Details daoDebtDetail = new DaoDebt_Details();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try ( PrintWriter out = response.getWriter()) {
            int fileId = Integer.parseInt(request.getParameter("id"));
            if (fileId == 0) {
                response.getWriter().println("File ID is required");
                return;
            }
            Debt_Details debtDetail = daoDebtDetail.findDebtDetailByID(fileId);
            if (debtDetail != null) {
                String fileName = debtDetail.getFileName();
                response.setContentType("APPLICATION/OCTET-STREAM");
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

                // Retrieve file content stream from database
                // Retrieve file content stream from database
                byte[] fileContent = debtDetail.getPath();
                InputStream inputStream = new ByteArrayInputStream(fileContent);
                OutputStream outputStream = response.getOutputStream();
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
                inputStream.close();
                outputStream.flush();

            } else {
                response.getWriter().println("File not found");
            }

        }

    }
}
