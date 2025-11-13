package com.example.demo.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Bank {

    @Id
    private long bankId;

    @Column(unique = true , nullable = false)
    private String bankName;

    @Column(unique = true , nullable = false)
    private String bankCode;


    @OneToMany(mappedBy = "bank" , cascade = CascadeType.ALL)
    @JsonIgnoreProperties("bank")
    private List<BranchDetails> branches;

    public Bank(){
        branches = new ArrayList<>();
    }

    public Bank(long bankId, String bankName, String bankCode, List<BranchDetails> branches) {
        this.bankId = bankId;
        this.bankName = bankName;
        this.bankCode = bankCode;
        this.branches = branches;
    }

    public long getBankId() {
        return bankId;
    }

    public void setBankId(long bankId) {
        this.bankId = bankId;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }


    public List<BranchDetails> getBranches() {
        return new ArrayList<>(branches);
    }

    public void addBranches(List<BranchDetails> branches) {
        this.branches.addAll(branches);
    }

    public void addBranch(BranchDetails branch){
        this.branches.add(branch);
    }


    @Override
    public String toString() {
        return "Bank{" +
                "bankId=" + bankId +
                ", bankName='" + bankName + '\'' +
                ", bankCode='" + bankCode + '\'' +
                ", branches=" + branches +
                '}';
    }
}
