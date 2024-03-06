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
public class Debt_Repayment {
    
    private int deptRepayId;
    private int deptId;
    private double amount;
    private String desciption;
    private Timestamp createdDate;
    private String createBy;
    private int isDelete;
    private String deleteBy;
    private Timestamp deleteAt;
    private int status;

    public Debt_Repayment() {
    }

    public Debt_Repayment(int deptRepayId, int deptId, double amount, String desciption, Timestamp createdDate, String createBy, int isDelete, String deleteBy, Timestamp deleteAt, int status) {
        this.deptRepayId = deptRepayId;
        this.deptId = deptId;
        this.amount = amount;
        this.desciption = desciption;
        this.createdDate = createdDate;
        this.createBy = createBy;
        this.isDelete = isDelete;
        this.deleteBy = deleteBy;
        this.deleteAt = deleteAt;
        this.status = status;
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

    public String getDesciption() {
        return desciption;
    }

    public void setDesciption(String desciption) {
        this.desciption = desciption;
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
    
    @Override
    public String toString() {
        return "Dept_Repayment{" + "deptRepayId=" + deptRepayId + ", deptId=" + deptId + ", amount=" + amount + ", desciption=" + desciption + ", createdDate=" + createdDate + ", createBy=" + createBy + ", isDelete=" + isDelete + ", deleteBy=" + deleteBy + ", deleteAt=" + deleteAt + '}';
    }


    
}
