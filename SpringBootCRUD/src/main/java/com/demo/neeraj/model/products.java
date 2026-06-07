package com.demo.neeraj.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class products {
    @Id
    private int proID;

    private String proName;
    private String proAdd;

    public products() {

    }


    // Constructor
    public products(int proID, String proName, String proAdd) {
        this.proID = proID;
        this.proName = proName;
        this.proAdd = proAdd;
    }

    // Getters and Setters
    public int getProID() {
        return proID;
    }

    public void setProID(int proID) {
        this.proID = proID;
    }

    public String getProName() {
        return proName;
    }

    public void setProName(String proName) {
        this.proName = proName;
    }

    public String getProAdd() {
        return proAdd;
    }

    public void setProAdd(String proAdd) {
        this.proAdd = proAdd;
    }
}