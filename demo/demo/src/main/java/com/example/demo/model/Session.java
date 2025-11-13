package com.example.demo.model;

import java.time.LocalDateTime;

public class Session {
    private String sessionKey;
    private String cardNumber;
    private LocalDateTime startTime;
    private LocalDateTime expireTime;


    public Session(String sessionKey, String cardNumber) {
        this.sessionKey = sessionKey;
        this.cardNumber = cardNumber;
        this.startTime = LocalDateTime.now();
        this.expireTime = this.startTime.plusMinutes(5);
    }

    public String getSessionKey() {
        return sessionKey;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getExpireTime() {
        return expireTime;
    }
}
