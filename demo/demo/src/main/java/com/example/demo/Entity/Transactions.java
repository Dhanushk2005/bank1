package com.example.demo.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Transactions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long transactionId;

    @Column(nullable = false)
    private LocalDateTime transactionDate;

    @Column(nullable = false)
    private String transactionType;

    private double beforeBalance;

    private double afterBalance;

    @ManyToOne
    @JoinColumn(name = "userAcccountNo")
    @JsonIgnoreProperties("transactions")
    private User user;

    public Transactions( String transactionType, double beforeBalance, double afterBalance, User user) {
        this.transactionDate = LocalDateTime.now();
        this.transactionType = transactionType;
        this.beforeBalance = beforeBalance;
        this.afterBalance = afterBalance;
        this.user = user;
    }
}
