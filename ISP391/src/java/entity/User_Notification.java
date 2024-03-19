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
    private Users user;
    private Notification noti;
    private Timestamp createdAt;
    private int isDelete;
    private Timestamp deleteAt;
    private String deleteBy;
    private int isSeen;

    public User_Notification() {
    }

    public User_Notification(int userNotiId, Users user, Notification noti, Timestamp createdAt, int isDelete, Timestamp deleteAt, String deleteBy, int isSeen) {
        this.userNotiId = userNotiId;
        this.user = user;
        this.noti = noti;
        this.createdAt = createdAt;
        this.isDelete = isDelete;
        this.deleteAt = deleteAt;
        this.deleteBy = deleteBy;
        this.isSeen = isSeen;
    }    

    
    public int getUserNotiId() {
        return userNotiId;
    }

    public void setUserNotiId(int userNotiId) {
        this.userNotiId = userNotiId;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public Notification getNoti() {
        return noti;
    }

    public void setNoti(Notification noti) {
        this.noti = noti;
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

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public String getDeleteBy() {
        return deleteBy;
    }

    public void setDeleteBy(String deleteBy) {
        this.deleteBy = deleteBy;
    }

    public int getIsSeen() {
        return isSeen;
    }

    public void setIsSeen(int isSeen) {
        this.isSeen = isSeen;
    }

    @Override
    public String toString() {
        return "User_Notification{" + "userNotiId=" + userNotiId + ", user=" + user + ", noti=" + noti + ", createdAt=" + createdAt + ", isDelete=" + isDelete + ", deleteAt=" + deleteAt + ", deleteBy=" + deleteBy + ", isSeen=" + isSeen + '}';
    }    

        

}
