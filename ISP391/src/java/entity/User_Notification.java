/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author PC
 */
public class User_Notification {
 private int userNotiId;
 private int userId;
 private int messId;

    public User_Notification() {
    }

    public User_Notification(int userNotiId, int userId, int messId) {
        this.userNotiId = userNotiId;
        this.userId = userId;
        this.messId = messId;
    }

    public int getUserNotiId() {
        return userNotiId;
    }

    public void setUserNotiId(int userNotiId) {
        this.userNotiId = userNotiId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getMessId() {
        return messId;
    }

    public void setMessId(int messId) {
        this.messId = messId;
    }

    @Override
    public String toString() {
        return "User_Notifications{" + "userNotiId=" + userNotiId + ", userId=" + userId + ", messId=" + messId + '}';
    }

 
}
