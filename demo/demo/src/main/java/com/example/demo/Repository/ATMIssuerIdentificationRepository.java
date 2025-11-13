package com.example.demo.Repository;


import com.example.demo.Entity.ATMIssuerIdentification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ATMIssuerIdentificationRepository extends JpaRepository<ATMIssuerIdentification , Long> {

    public ATMIssuerIdentification findByIINNumber(long IINNumber);

    public Boolean existsByIINNumber(long IINNumber);
}
