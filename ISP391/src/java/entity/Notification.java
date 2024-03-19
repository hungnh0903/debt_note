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
public class Notification {

    private int messId;
    private String messType;
    private int senderId;
    private String messContent;
    private Timestamp createdDate;
    private int isDelete;
    private Timestamp deleteAt;
    private String deleteBy;
    private String note;

    public Notification() {
    }

    public Notification(int messId) {
        this.messId = messId;
    }

    public Notification(int messId, String messType, int senderId, String messContent, Timestamp createdDate, int isDelete, Timestamp deleteAt, String deleteBy, String note) {
        this.messId = messId;
        this.messType = messType;
        this.senderId = senderId;
        this.messContent = messContent;
        this.createdDate = createdDate;
        this.isDelete = isDelete;
        this.deleteAt = deleteAt;
        this.deleteBy = deleteBy;
        this.note = note;
    }   

    public int getMessId() {
        return messId;
    }

    public void setMessId(int messId) {
        this.messId = messId;
    }

    public String getMessType() {
        return messType;
    }

    public void setMessType(String messType) {
        this.messType = messType;
    }

    public int getSenderId() {
        return senderId;
    }

    public void setSenderId(int senderId) {
        this.senderId = senderId;
    }

    public String getMessContent() {
        return messContent;
    }

    public void setMessContent(String messContent) {
        this.messContent = messContent;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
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

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    } 

    @Override
    public String toString() {
        return "Notification{" + "messId=" + messId + ", messType=" + messType + ", senderId=" + senderId + ", messContent=" + messContent + ", createdDate=" + createdDate + ", isDelete=" + isDelete + ", deleteAt=" + deleteAt + ", deleteBy=" + deleteBy + ", note=" + note + '}';
    }
    

}
