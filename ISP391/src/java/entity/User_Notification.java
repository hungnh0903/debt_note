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
public class User_Notification {

    private int userNotiId;
    private Users userId;
    private Notification messId;
    private int isDelete;
    private Timestamp deleteAt;

    public User_Notification() {
    }

    public User_Notification(int userNotiId, Users userId, Notification messId) {
        this.userNotiId = userNotiId;
        this.userId = userId;
        this.messId = messId;
    }

    public User_Notification(int userNotiId, Users userId, Notification messId, int isDelete, Timestamp deleteAt) {
        this.userNotiId = userNotiId;
        this.userId = userId;
        this.messId = messId;
        this.isDelete = isDelete;
        this.deleteAt = deleteAt;
    }

    
    public int getUserNotiId() {
        return userNotiId;
    }

    public void setUserNotiId(int userNotiId) {
        this.userNotiId = userNotiId;
    }

    public Users getUserId() {
        return userId;
    }

    public void setUserId(Users userId) {
        this.userId = userId;
    }

    public Notification getMessId() {
        return messId;
    }

    public void setMessId(Notification messId) {
        this.messId = messId;
    }

    public int getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(int isDelete) {
        this.isDelete = isDelete;
    }

    public Timestamp getDeleteAt() {
        return deleteAt;
    }

    public void setDeleteAt(Timestamp deleteAt) {
        this.deleteAt = deleteAt;
    }

    @Override
    public String toString() {
        return "User_Notification{" + "userNotiId=" + userNotiId + ", userId=" + userId + ", messId=" + messId + ", \u00edsDelete=" + isDelete + ", deleteAt=" + deleteAt + '}';
    }

        

}
