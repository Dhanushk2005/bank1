package com.example.demo.Service;

import com.example.demo.Entity.ATMCardDetails;
import com.example.demo.Entity.Transactions;
import com.example.demo.Entity.User;
import com.example.demo.Repository.ATMCardDetailsRepository;
import com.example.demo.Repository.TransactionsRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.model.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class ATMService {
    @Autowired
    private ATMCardDetailsRepository atmCardDetailsRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SessionService sessionService;

    @Autowired
    private TransactionsRepository transactionsRepository;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public ResponseEntity<String> withdraw(long amount , String sessionId){

        if(!sessionService.isValidVerifiedSession(sessionId)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Session Time out !!! Login again");
        }

        User user = getUserforSession(sessionId);

        if(user == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Time out or Something occured!! Try again ");
        }

        double balance = user.getBalance();
        if(balance < amount){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("The Requested process cannot be processed, Please give correct Credentials and valid amount ");
        }

        user.setBalance(balance - amount);
        Transactions transactions = new Transactions(
            "Withdraw",
                balance,
                user.getBalance(),
                user
        );
        user.add
        userRepository.save(user);
        return ResponseEntity.ok(String.valueOf(user.getBalance()));
    }


    public ResponseEntity<?> getMiniStatement(String sessionId){
        if(!sessionService.isValidVerifiedSession(sessionId)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Session Time out !!! Login again");
        }

        User user = getUserforSession(sessionId);

        if(user == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Time out or Something occured!! Try again ");
        }

        return ResponseEntity.ok(transactionsRepository.findTop10ByUserOrderByTransactionIdDesc(user));
    }

    public ResponseEntity<String> getBalance(String sessionId){

        if(!sessionService.isValidVerifiedSession(sessionId)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Session Time out !!! Login again");
        }

        User user = getUserforSession(sessionId);

        if(user == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Time out or Something occured!! contact your bank branch ");
        }

        return ResponseEntity.ok(String.valueOf(user.getBalance()));
    }


    public ResponseEntity<String> changePin(String sessionId , String newPin){

        if(!sessionService.isValidPinChangeSession(sessionId)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Session Time out !!! Login again");
        }

        if(!isValidPin(newPin)){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("The give Password is not accepted, so try another ");
        }
        ATMCardDetails atmCardDetails = atmCardDetailsRepository.findByCardNumber(sessionService.getCardNumberForPinChanging(sessionId));

        if(atmCardDetails == null){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Session Time out !!! Login again");
        }
        User user = atmCardDetails.getUser();

        if(user == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Time out or Something occured!! contact your bank branch ");
        }

        String newEncodedPin = encoder.encode(newPin);

        atmCardDetails.setMpin(newEncodedPin);

        atmCardDetailsRepository.save(atmCardDetails);

        return ResponseEntity.status(HttpStatus.OK).body("Pin Changed successfully ");
    }

    public boolean isValidPin(String newPin){
        if(newPin.length() != 4){
            return false;
        }
        for (char ch : newPin.toCharArray()){
            if(ch < '0' || ch > '9'){
                return false;
            }
        }
        return true;
    }


    public User getUserforSession(String sessionId){

        ATMCardDetails atmCardDetails = atmCardDetailsRepository.findByCardNumber(sessionService.getCardNumberForVerified(sessionId));

        if(atmCardDetails == null){
            return null;
        }

        return atmCardDetails.getUser();
    }
}
