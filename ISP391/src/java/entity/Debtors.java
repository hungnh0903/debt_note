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
public class Debtors {
    
    private int debtID;
    private int uid;
    private String partnerName;
    private String partnerAddress;
    private String partnerPhone;
    private String partnerEmail;
    private double totalAmount;    
    private Timestamp createdDate;
    private String createBy;
    private int isDelete;
    private Timestamp deleteAt;
    private String deleteBy;
    private String description;
    private int debtorID;
    private int isConfirm;
    
    public Debtors() {
        
    }

    public Debtors(int debtID, int uid, String partnerName, String partnerAddress, String partnerPhone, String partnerEmail, double totalAmount, Timestamp createdDate, String createBy, int isDelete, Timestamp deleteAt, String deleteBy, String description, int debtorID, int isConfirm) {
        this.debtID = debtID;
        this.uid = uid;
        this.partnerName = partnerName;
        this.partnerAddress = partnerAddress;
        this.partnerPhone = partnerPhone;
        this.partnerEmail = partnerEmail;
        this.totalAmount = totalAmount;
        this.createdDate = createdDate;
        this.createBy = createBy;
        this.isDelete = isDelete;
        this.deleteAt = deleteAt;
        this.deleteBy = deleteBy;
        this.description = description;
        this.debtorID = debtorID;
        this.isConfirm = isConfirm;
    }
    

    public Debtors(int debtID, int uid, String partnerName, String partnerAddress, String partnerPhone, String partnerEmail, Timestamp createdDate, String createBy, int isDelete, Timestamp deleteAt, String deleteBy, String description,double totalAmount, int debtorID) {
        this.debtID = debtID;
        this.uid = uid;
        this.partnerName = partnerName;
        this.partnerAddress = partnerAddress;
        this.partnerPhone = partnerPhone;
        this.partnerEmail = partnerEmail;
        this.createdDate = createdDate;
        this.createBy = createBy;
        this.isDelete = isDelete;
        this.deleteAt = deleteAt;
        this.deleteBy = deleteBy;
        this.description = description;
        this.totalAmount = totalAmount;
        this.debtorID = debtorID;
    }

    public int getDebtID() {
        return debtID;
    }

    public void setDebtID(int debtID) {
        this.debtID = debtID;
    }
    
    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String getPartnerName() {
        return partnerName;
    }

    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    public String getPartnerAddress() {
        return partnerAddress;
    }

    public void setPartnerAddress(String partnerAddress) {
        this.partnerAddress = partnerAddress;
    }

    public String getPartnerPhone() {
        return partnerPhone;
    }

    public void setPartnerPhone(String partnerPhone) {
        this.partnerPhone = partnerPhone;
    }

    public String getPartnerEmail() {
        return partnerEmail;
    }

    public void setPartnerEmail(String partnerEmail) {
        this.partnerEmail = partnerEmail;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDebtorID() {
        return debtorID;
    }

    public void setDebtorID(int debtorID) {
        this.debtorID = debtorID;
    }

    public int getIsConfirm() {
        return isConfirm;
    }

    public void setIsConfirm(int isConfirm) {
        this.isConfirm = isConfirm;
    }
    
    @Override
    public String toString() {
        return "Debtors{" + "debtID=" + debtID + ", uid=" + uid + ", partnerName=" + partnerName + ", partnerAddress=" + partnerAddress + ", partnerPhone=" + partnerPhone + ", partnerEmail=" + partnerEmail + ", totalAmount=" + totalAmount + ", createdDate=" + createdDate + ", createBy=" + createBy + ", isDelete=" + isDelete + ", deleteAt=" + deleteAt + ", deleteBy=" + deleteBy + ", description=" + description + ", debtorID=" + debtorID + '}';
    }

}
