package com.example.demo.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class BranchDetails {
    @Id
    private long branchCode;

    private String bankName;

    @Column(unique = true , nullable = false)
    private String branch;

    @Column(unique = true , nullable = false)
    private String IFSCCode;
    private String managerName;

    @OneToMany(mappedBy = "branch" , cascade = CascadeType.ALL)
    @JsonIgnoreProperties("branch")
    private List<User> users;

    @ManyToOne
    @JoinColumn(name = "bankId")
    @JsonIgnoreProperties("branches")
    private Bank bank;

    public BranchDetails(){
        users = new ArrayList<>();
    }

    public BranchDetails(long branchCode, String bankName, String branch, String IFSCCode, List<User> users, Bank bank , String managerName) {
        this.branchCode = branchCode;
        this.bankName = bankName;
        this.branch = branch;
        this.IFSCCode = IFSCCode;
        this.users = users;
        this.bank = bank;
        this.managerName = managerName;
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public void addUsers(User user){
        users.add(user);
    }

    public long getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(long branchCode) {
        this.branchCode = branchCode;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getIFSCCode() {
        return IFSCCode;
    }

    public void setIFSCCode(String IFSCCode) {
        this.IFSCCode = IFSCCode;
    }

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }


    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    @Override
    public String toString() {
        return "BranchDetails{" +
                "branchCode=" + branchCode +
                ", bankName='" + bankName + '\'' +
                ", branch='" + branch + '\'' +
                ", IFSCCode='" + IFSCCode + '\'' +
                ", managerName='" + managerName + '\'' +
                ", users=" + users +
                ", bank=" + bank +
                '}';
    }
}
