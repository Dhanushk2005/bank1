package com.example.demo.Generator;

import com.example.demo.Entity.*;
import com.example.demo.Repository.ATMCardDetailsRepository;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class NumberGenerator {

    public String numberGenerate(BranchDetails branch , long userId){
        StringBuilder sb = new StringBuilder();
        Bank bank = branch.getBank();
        sb.append(bank.getBankId());


        String branchCodeFormat = String.format("%04d" , branch.getBranchCode());
        sb.append(branchCodeFormat);


        String format = String.format("%06d",userId);
        sb.append(format);


        return sb.toString();
    }

    public String IFSCGenerator(String bankCode , long branchCode){
        String ifsc = bankCode + "0" + String.format("%04d",branchCode);
        return ifsc;
    }

    public String cardNumberGenerator(ATMIssuerIdentification atmIssuerIdentification , long newCardNumber){

        String formatedCardNumber = String.format("%08d" , newCardNumber);
        String formatedIINNumber = String.format("%06d" , atmIssuerIdentification.getIINNumber());
        String formatedCardTypeId = String.format("%02d" , atmIssuerIdentification.getCardTypeId());

        StringBuilder sb = new StringBuilder();

        sb.append(formatedIINNumber);
        sb.append(formatedCardTypeId);
        sb.append(formatedCardNumber);

        return sb.toString();
    }

    public int CVVGenerator(){
        int cvv = 0;
        Random rand = new Random();
        for (int i = 0 ;i < 3 ; i++){
            int n = rand.nextInt(9);
            cvv = (cvv * 10) + (n + 1);
        }
        return cvv;
    }

    public String MPinGenerator(){
        Random random = new Random();
        int pin = 0;
        for (int i = 0 ;i < 4 ; i++){
            pin  = (pin * 10) + (random.nextInt(9) + 1);
        }

        return String.valueOf(pin);
    }

}
