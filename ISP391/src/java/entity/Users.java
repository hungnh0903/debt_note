/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.sql.Date;
import java.sql.Timestamp;

/**
 *
 * @author PC
 */
public class Users {

    private int uid;
    private String fullName;
    private String userName;
    private String password;
    private String address;
    private String phone;
    private String email;
    private int isAdmin;
    private Timestamp createdDate;
    private Timestamp updateAt;
    private String createBy;
    private int isDelete;
    private Timestamp deleteAt;
    private String deleteBy;

    public Users() {
    }

    public Users(int uid) {
        this.uid = uid;
    }

    public Users(String fullName, String userName, String address, String phone, String email) {
        this.fullName = fullName;
        this.userName = userName;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }
    
    public Users(int uid, String fullName, String userName, String password, String address, String phone, String email, int isAdmin, Timestamp createdDate, Timestamp updateAt, String createBy, int isDelete, Timestamp deleteAt, String deleteBy) {
        this.uid = uid;
        this.fullName = fullName;
        this.userName = userName;
        this.password = password;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.isAdmin = isAdmin;
        this.createdDate = createdDate;
        this.updateAt = updateAt;
        this.createBy = createBy;
        this.isDelete = isDelete;
        this.deleteAt = deleteAt;
        this.deleteBy = deleteBy;
    }
          
    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getIsAdmin() {
        return isAdmin;
    }

    public void setIsAdmin(int isAdmin) {
        this.isAdmin = isAdmin;
    }


    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public Timestamp getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(Timestamp updateAt) {
        this.updateAt = updateAt;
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

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }

    public Timestamp getDeleteAt() {
        return deleteAt;
    }

    public void setDeleteAt(Timestamp deleteAt) {
        this.deleteAt = deleteAt;
    }

    @Override
    public String toString() {
        return "Users{" + "uid=" + uid + ", fullanme=" + fullName + ", username=" + userName + ", password=" + password + ", address=" + address + ", phone=" + phone + ", email=" + email + ", isAdmin=" + isAdmin + ", updateAt=" + updateAt + ", createAt=" + createdDate + ", createBy=" + createBy + ", isDelete=" + isDelete + ", deleteBy=" + deleteBy + ", deleteDate=" + deleteAt + '}';
    }

    
}
