package com.example.demo.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class ATMIssuerIdentification {

    @Id
    private long IINNumber;

    @Column(nullable = false)
    private String IINName;
    private String country;
    private String cardType;
    private int cardTypeId;
    private String level;

    @OneToMany(mappedBy = "issuer" , cascade = CascadeType.ALL)
    @JsonIgnoreProperties("issuer")
    private List<ATMCardDetails> ATMCards;

    public ATMIssuerIdentification() {
        ATMCards = new ArrayList<>();
    }

    public ATMIssuerIdentification(long IINNumber, String IINName, String country, String cardType, int cardTypeId, String level, List<ATMCardDetails> ATMCards) {
        this.IINNumber = IINNumber;
        this.IINName = IINName;
        this.country = country;
        this.cardType = cardType;
        this.cardTypeId = cardTypeId;
        this.level = level;
        this.ATMCards = ATMCards;
    }

    public long getIINNumber() {
        return IINNumber;
    }

    public void setIINNumber(long IINNumber) {
        this.IINNumber = IINNumber;
    }

    public String getIINName() {
        return IINName;
    }

    public void setIINName(String IINName) {
        this.IINName = IINName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public int getCardTypeId() {
        return cardTypeId;
    }

    public void setCardTypeId(int cardTypeId) {
        this.cardTypeId = cardTypeId;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public List<ATMCardDetails> getATMCard() {
        return ATMCards;
    }

    public void addATMCards(List<ATMCardDetails> ATMCards) {
        this.ATMCards.addAll(ATMCards);
    }

    public void addATMCard(ATMCardDetails ATMCard) {
        this.ATMCards.add(ATMCard);
    }

    @Override
    public String toString() {
        return "ATMIssuerIdentification{" +
                "cardType='" + cardType + '\'' +
                ", IINNumber=" + IINNumber +
                ", IINName='" + IINName + '\'' +
                ", country='" + country + '\'' +
                ", cardTypeId=" + cardTypeId +
                ", level='" + level + '\'' +
                ", ATMCards=" + ATMCards +
                '}';
    }
}
