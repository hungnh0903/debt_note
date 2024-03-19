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
public class Feedback {
    private int fid;
    private String description;
    private Timestamp createdAt;
    private int isDelete;
    private Timestamp deletedAt;
    private String DeletedBy;
    private int uid;

    public Feedback() {
    }

    public Feedback(int fid, String description, Timestamp createdAt, int uid) {
        this.fid = fid;
        this.description = description;
        this.createdAt = createdAt;
        this.uid = uid;
    }

    public Feedback(int fid, String description, Timestamp createdAt, int isDelete, Timestamp deletedAt, String DeletedBy, int uid) {
        this.fid = fid;
        this.description = description;
        this.createdAt = createdAt;
        this.isDelete = isDelete;
        this.deletedAt = deletedAt;
        this.DeletedBy = DeletedBy;
        this.uid = uid;
    }

    public int getFid() {
        return fid;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public int getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(int isDelete) {
        this.isDelete = isDelete;
    }

    public Timestamp getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(Timestamp deletedAt) {
        this.deletedAt = deletedAt;
    }

    public String getDeletedBy() {
        return DeletedBy;
    }

    public void setDeletedBy(String DeletedBy) {
        this.DeletedBy = DeletedBy;
    }

    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    @Override
    public String toString() {
        return "Feedback{" + "fid=" + fid + ", description=" + description + ", createdAt=" + createdAt + ", isDelete=" + isDelete + ", deletedAt=" + deletedAt + ", DeletedBy=" + DeletedBy + ", uid=" + uid + '}';
    }
    
}
