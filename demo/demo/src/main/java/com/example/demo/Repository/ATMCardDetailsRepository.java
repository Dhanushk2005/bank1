package com.example.demo.Repository;

import com.example.demo.Entity.ATMCardDetails;
import com.example.demo.Entity.ATMIssuerIdentification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ATMCardDetailsRepository extends JpaRepository<ATMCardDetails , String> {

    public ATMCardDetails findByCardNumber(String cardNumber);

    public Boolean existsByCardNumber(String cardNumber);

    @Query("SELECT MAX(a.cardValue) from ATMCardDetails a WHERE a.issuer = :issuer")
    public Long findMaxCardId(@Param("issuer") ATMIssuerIdentification issuer);
}
