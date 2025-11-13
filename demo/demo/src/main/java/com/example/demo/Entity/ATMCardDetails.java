package com.example.demo.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class ATMCardDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;


    @Column(nullable = false)
    private long cardValue;

    @Column(unique = true , nullable = false)
    private String cardNumber;
    private String mpin;
    private LocalDate expireDate;
    private int CVV;

    @ManyToOne
    @JoinColumn(name = "accountNo")
    @JsonIgnoreProperties("ATMCards")
    private User user;

    @ManyToOne
    @JoinColumn(name = "issuerId")
    @JsonIgnoreProperties("ATMCards")
    private ATMIssuerIdentification issuer;


    public ATMCardDetails() {
    }

    public ATMCardDetails(long cardValue, String cardNumber, String mpin, LocalDate expireDate, int CVV, User user, ATMIssuerIdentification issuer) {
        this.cardValue = cardValue;
        this.cardNumber = cardNumber;
        this.mpin = mpin;
        this.expireDate = expireDate;
        this.CVV = CVV;
        this.user = user;
        this.issuer = issuer;
    }

    public long getCardValue() {
        return cardValue;
    }

    public void setCardValue(long cardValue) {
        this.cardValue = cardValue;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getMpin() {
        return mpin;
    }

    public void setMpin(String mpin) {
        this.mpin = mpin;
    }

    public LocalDate getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(LocalDate expireDate) {
        this.expireDate = expireDate;
    }

    public int getCVV() {
        return CVV;
    }

    public void setCVV(int CVV) {
        this.CVV = CVV;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ATMIssuerIdentification getIssuer() {
        return issuer;
    }

    public void setIssuer(ATMIssuerIdentification issuer) {
        this.issuer = issuer;
    }

    @Override
    public String toString() {
        return "ATMCardDetails{" +
                "cardValue=" + cardValue +
                ", cardNumber='" + cardNumber + '\'' +
                ", mpin='" + mpin + '\'' +
                ", expireDate=" + expireDate +
                ", CVV=" + CVV +
                ", user=" + user +
                ", issuer=" + issuer +
                '}';
    }
}
