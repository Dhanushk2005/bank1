package com.example.demo.Controller;

import com.example.demo.Entity.ATMCardDetails;
import com.example.demo.Service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;
import java.time.LocalDate;

@RestController
@RequestMapping("/bank")
public class BankController {

    @Autowired
    private BankService bankService;


    @PostMapping("/createAccount")
    public ResponseEntity<String> createAccount(
            @RequestParam(name = "firstName") String firstName,
            @RequestParam(name = "lastName") String lastName,
            @RequestParam(name = "dateOfBirth") LocalDate dateOfBirth,
            @RequestParam(name = "phoneNumber") BigInteger phoneNumber,
            @RequestParam(name = "email") String email,
            @RequestParam(name = "address") String address,
            @RequestParam(name = "isActive") Boolean isActive,
            @RequestParam(name = "accountType") String accountType,
            @RequestParam(name = "branchCode") long branchCode
    ){
        return bankService.createUserAccount(firstName, lastName, dateOfBirth, phoneNumber, email, address, isActive, accountType, branchCode);
    }

    @PostMapping("/addBranch")
    public ResponseEntity<String> addBranch(
            @RequestParam("bankId") long bankId,
            @RequestParam("branchName") String branchName,
            @RequestParam("managerName") String managerName){
        return bankService.addBranchService(branchName , bankId , managerName);
    }

    @PostMapping("createATMCard")
    public ResponseEntity<String> createATMCard(String accountNumber , long IINNumber){
        return bankService.createATMCard(accountNumber , IINNumber);
    }
}
