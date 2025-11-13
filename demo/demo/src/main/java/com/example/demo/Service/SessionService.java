package com.example.demo.Service;

import com.example.demo.Entity.ATMCardDetails;
import com.example.demo.Entity.User;
import com.example.demo.Repository.ATMCardDetailsRepository;
import com.example.demo.model.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class SessionService {
    @Autowired
    private ATMCardDetailsRepository atmCardDetailsRepository;

    //Pin Encoder
    private BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    //Session Manager
    private final Map<String , Session> ATMSessions = new HashMap<>();
    private final Map<String , Session> verifiedSession = new HashMap<>();
    private final Map<String , Session> pinChangeSessions = new HashMap<>();

    public ResponseEntity<String> getATMSession(String cardNumber , int cvv , LocalDate expireDate){
        ATMCardDetails atmCardDetails = atmCardDetailsRepository.findByCardNumber(cardNumber);

        if(
                !expireDate.isEqual(atmCardDetails.getExpireDate()) || cvv != (atmCardDetails.getCVV())
        ){
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
        }

        String sessionId = UUID.randomUUID().toString();
        Session session = new Session(
                sessionId,
                cardNumber
        );
        ATMSessions.put(sessionId , session);

        new Thread(() -> {
            try {
                Thread.sleep(2 * 60 * 1000);
                ATMSessions.remove(sessionId);
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }).start();

        return ResponseEntity.ok(sessionId);
    }

    public ResponseEntity<String> getVerifiedSession(String ATMSessionId  , String mpin){

        if(!isValidSession(ATMSessionId)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Session Time out !!! Login again");
        }

        ATMCardDetails atmCardDetails = atmCardDetailsRepository.findByCardNumber(getCardNumber(ATMSessionId));

        if(atmCardDetails == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Account Not Found !! Try contact your bank branch ");
        }

        if(
                !bCryptPasswordEncoder.matches(mpin , atmCardDetails.getMpin())
        ){
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
        }

        String sessionId = UUID.randomUUID().toString();

        Session session = new Session(
                sessionId,
                atmCardDetails.getCardNumber()
        );
        verifiedSession.put(sessionId , session);

        new Thread(() -> {
            try {
                Thread.sleep(5 * 60 * 1000);
                verifiedSession.remove(sessionId);
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }).start();
        ATMSessions.remove(ATMSessionId);

        return ResponseEntity.ok(sessionId);
    }


    public ResponseEntity<String> getPinChangeSession(String ATMSessionId, String accountNo , BigInteger phoneNo){

        if(!isValidSession(ATMSessionId)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Session Time out !!! Login again");
        }

        ATMCardDetails atmCardDetails = atmCardDetailsRepository.findByCardNumber(getCardNumber(ATMSessionId));

        if(atmCardDetails == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Account Not Found !! Try contact your bank branch ");
        }

        User user = atmCardDetails.getUser();

        if(user == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Account Not Found !! Try contact your bank branch ");
        }
        if(
                !user.getAccountNumber().equals(accountNo) ||
                !phoneNo.equals(user.getPhoneNumber())
        ){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials !! Please Enter valid Credentials ");
        }

        String pinChangeSessionId = UUID.randomUUID().toString();

        Session session = new Session(
                pinChangeSessionId,
                atmCardDetails.getCardNumber()
        );

        pinChangeSessions.put(pinChangeSessionId , session);
        new Thread(() -> {
            try {
                Thread.sleep(3 * 60 * 1000);
                pinChangeSessions.remove(pinChangeSessionId);
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }).start();

        ATMSessions.remove(ATMSessionId);

        return ResponseEntity.status(HttpStatus.OK).body(pinChangeSessionId);

    }


    public boolean isValidSession(String sessionId){
        if(ATMSessions.containsKey(sessionId)){
           return true;
        }
        return false;
    }

    public boolean isValidVerifiedSession(String sessionId){
        if(verifiedSession.containsKey(sessionId)){
            return true;
        }
        return false;
    }

    public boolean isValidPinChangeSession(String sessionId){
        if(pinChangeSessions.containsKey(sessionId)){
            return true;
        }
        return false;
    }

    public String getCardNumber(String sessionId){
        return ATMSessions.get(sessionId).getCardNumber();
    }

    public String getCardNumberForVerified(String sessionId){
        return verifiedSession.get(sessionId).getCardNumber();
    }

    public String getCardNumberForPinChanging(String sessionId){
        return pinChangeSessions.get(sessionId).getCardNumber();
    }
}
