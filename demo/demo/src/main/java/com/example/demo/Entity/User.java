package com.example.demo.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userId;

    @Column(nullable = false, unique = true)
    private String accountNumber;
    private double balance = 0;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private BigInteger PhoneNumber;
    private String Email;
    private String Address;
    private Boolean isActive;
    private String AccountType;


    @ManyToOne
    @JoinColumn(name = "branchCode")
    @JsonIgnoreProperties("users")
    private BranchDetails branch;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("user")
    private List<ATMCardDetails> ATMCards;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("user")
    private List<Transactions> transactions;

    public User() {
        ATMCards = new ArrayList<>();
    }

    public User(String accountNumber, String firstName, String lastName, LocalDate dateOfBirth, BigInteger phoneNumber, String email, String address, Boolean isActive, String accountType, BranchDetails branch, List<ATMCardDetails> ATMCards) {
        this.accountNumber = accountNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        PhoneNumber = phoneNumber;
        Email = email;
        Address = address;
        this.isActive = isActive;
        AccountType = accountType;
        this.branch = branch;
        this.ATMCards = ATMCards;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Transactions> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public BigInteger getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(BigInteger phoneNumber) {
        PhoneNumber = phoneNumber;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public String getAccountType() {
        return AccountType;
    }

    public void setAccountType(String accountType) {
        AccountType = accountType;
    }

    public BranchDetails getBranch() {
        return branch;
    }

    public void setBranch(BranchDetails branch) {
        this.branch = branch;
    }

    public List<ATMCardDetails> getATMCards() {
        return new ArrayList<>(ATMCards);
    }

    public void addATMCards(List<ATMCardDetails> ATMCards) {
        this.ATMCards.addAll(ATMCards);
    }

    public void addATMCard(ATMCardDetails ATMCard) {
        this.ATMCards.add(ATMCard);
    }

    public void setTransactions(List<Transactions> transactions) {
        this.transactions = transactions;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", PhoneNumber=" + PhoneNumber +
                ", Email='" + Email + '\'' +
                ", Address='" + Address + '\'' +
                ", isActive=" + isActive +
                ", AccountType='" + AccountType + '\'' +
                ", branch=" + branch +
                ", ATMCards=" + ATMCards +
                ", transactions=" + transactions +
                '}';
    }
}
