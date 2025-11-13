package com.example.demo.Service;

import com.example.demo.Entity.*;
import com.example.demo.Generator.NumberGenerator;
import com.example.demo.Repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.sql.Array;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

@Service
public class BankService {

    //Repositories
    @Autowired
    private BankRepository bankRepository;

    @Autowired
    private BranchRepository branchRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ATMIssuerIdentificationRepository atmIssuerIdentificationRepository;

    @Autowired
    private ATMCardDetailsRepository atmCardDetailsRepository;

    //Date Encoder
    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();


    //Generators
    @Autowired
    private NumberGenerator numberGenerator;

    public ResponseEntity<String> createUserAccount(
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        BigInteger phoneNumber,
        String email,
        String address,
        Boolean isActive,
        String accountType,
        long branchCode
    ){
        if(!branchRepository.existsByBranchCode(branchCode)){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(("The Branch for the Give BranchCode doesn't exists "));
        }
        Long last = userRepository.findLastUser();
        if(last == null){
            last = 0l;
        }
        BranchDetails branch = branchRepository.findByBranchCode(branchCode);
        String accountNumber = numberGenerator.numberGenerate(branch , last + 1);

        User user = new User(
                accountNumber , firstName , lastName , dateOfBirth , phoneNumber , email ,
                address , isActive , accountType , branch , new ArrayList<>()
        );

        branch.addUsers(user);

        branchRepository.save(branch);
        return ResponseEntity.ok("Account Create Successfully");
    }


    public ResponseEntity<String> addBranchService(String branchName , long bankId, String managerName){
        if(branchRepository.existsByBranch(branchName)){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(("The Branch Name already exists"));
        }
        if(!bankRepository.existsByBankId(bankId)){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("The Bank for the Given BankId doesn't exists ");
        }


        Long maxBranchCode = branchRepository.findMaxBranchCode();
        long newBranchCode = (maxBranchCode == null) ? 1 : maxBranchCode + 1;

        Bank bank = bankRepository.findByBankId(bankId);
        String IFSC = numberGenerator.IFSCGenerator(bank.getBankCode() , newBranchCode);
        BranchDetails branchDetails = new BranchDetails(
                newBranchCode,
                bank.getBankName(),
                branchName,
                IFSC,
                new ArrayList<>(),
                bank,
                managerName
        );
        bank.addBranch(branchDetails);
        bankRepository.save(bank);

        return ResponseEntity.ok("Branch created Successfully");
    }

    public ResponseEntity<String> createATMCard(String userAccountNo , long IINNumber){
        if(!userRepository.existsByAccountNumber(userAccountNo)){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("The Given user Account Number doesn't exist ");
        }

        if(!atmIssuerIdentificationRepository.existsByIINNumber(IINNumber)){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("The Given ATM Card Issuer Number doesn't exist ");
        }
        User user = userRepository.findByAccountNumber(userAccountNo);

        ATMIssuerIdentification atmIssuerIdentification = atmIssuerIdentificationRepository.findByIINNumber(IINNumber);

        Long maxCardNumber = atmCardDetailsRepository.findMaxCardId(atmIssuerIdentification);

        maxCardNumber = (maxCardNumber == null)? 0 : maxCardNumber;

        String cardNumber = numberGenerator.cardNumberGenerator(atmIssuerIdentification , maxCardNumber + 1);

        LocalDate currentDate = YearMonth.now().atEndOfMonth();

        LocalDate expireDate = currentDate.plusYears(5);

        int cvv = numberGenerator.CVVGenerator();

        String MPin = bCryptPasswordEncoder.encode(numberGenerator.MPinGenerator());

        ATMCardDetails atmCardDetails = new ATMCardDetails(
                maxCardNumber + 1 ,
                cardNumber,
                MPin,
                expireDate,
                cvv,
                user,
                atmIssuerIdentification
        );
        atmIssuerIdentification.addATMCard(atmCardDetails);
        atmIssuerIdentificationRepository.save(atmIssuerIdentification);
        user.addATMCard(atmCardDetails);
        return ResponseEntity.ok("ATM Card for " + userAccountNo + "Created Successfully");
    }
}
