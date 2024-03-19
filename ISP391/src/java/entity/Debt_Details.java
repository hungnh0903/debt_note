/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.sql.Timestamp;

/**
 *
 * @author PC
 */
public class Debt_Details {

    private int deptRepayId;
    private int deptId;
    private double amount;
    private String description;
    private Timestamp createdDate;
    private String createBy;
    private int isDelete;
    private String deleteBy;
    private Timestamp deleteAt;
    private int status;
    private int isConfirm;
    private String fileName;
    private String path;

    public Debt_Details() {
    }

    public Debt_Details(int deptRepayId, double amount, String description, Timestamp createdDate, int status) {
        this.deptRepayId = deptRepayId;
        this.amount = amount;
        this.description = description;
        this.createdDate = createdDate;
        this.status = status;
    }

    public Debt_Details(int deptRepayId, int deptId, double amount, String description, Timestamp createdDate, String createBy, int isDelete, String deleteBy, Timestamp deleteAt, int status, int isConfirm, String fileName, String path) {
        this.deptRepayId = deptRepayId;
        this.deptId = deptId;
        this.amount = amount;
        this.description = description;
        this.createdDate = createdDate;
        this.createBy = createBy;
        this.isDelete = isDelete;
        this.deleteBy = deleteBy;
        this.deleteAt = deleteAt;
        this.status = status;
        this.isConfirm = isConfirm;
        this.fileName = fileName;
        this.path = path;
    }
    public Debt_Details(int deptRepayId, int deptId, double amount, Timestamp createdDate, String createBy, int isDelete, String deleteBy, Timestamp deleteAt,  String description,int status, int isConfirm) {
        this.deptRepayId = deptRepayId;
        this.deptId = deptId;
        this.amount = amount;
        this.description = description;
        this.createdDate = createdDate;
        this.createBy = createBy;
        this.isDelete = isDelete;
        this.deleteBy = deleteBy;
        this.deleteAt = deleteAt;
        this.status = status;
        this.isConfirm = isConfirm;
    }


    public int getDeptRepayId() {
        return deptRepayId;
    }

    public void setDeptRepayId(int deptRepayId) {
        this.deptRepayId = deptRepayId;
    }

    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public int getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(int isDelete) {
        this.isDelete = isDelete;
    }

    public String getDeleteBy() {
        return deleteBy;
    }

    public void setDeleteBy(String deleteBy) {
        this.deleteBy = deleteBy;
    }

    public Timestamp getDeleteAt() {
        return deleteAt;
    }

    public void setDeleteAt(Timestamp deleteAt) {
        this.deleteAt = deleteAt;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getIsConfirm() {
        return isConfirm;
    }

    public void setIsConfirm(int isConfirm) {
        this.isConfirm = isConfirm;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    @Override
    public String toString() {
        return "Debt_Details{" + "deptRepayId=" + deptRepayId + ", deptId=" + deptId + ", amount=" + amount + ", description=" + description + ", createdDate=" + createdDate + ", createBy=" + createBy + ", isDelete=" + isDelete + ", deleteBy=" + deleteBy + ", deleteAt=" + deleteAt + ", status=" + status + ", isConfirm=" + isConfirm + ", fileName=" + fileName + ", path=" + path + '}';
    }

    
}
