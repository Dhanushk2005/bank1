package com.example.demo.Controller;


import com.example.demo.Service.ATMService;
import com.example.demo.Service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;
import java.time.LocalDate;

@RestController
@RequestMapping("/ATM")
public class ATMController {
    @Autowired
    private ATMService atmService;

    @Autowired
    private SessionService sessionService;

    @PostMapping("/getATMSession")
    public ResponseEntity<String> getSession(
            @RequestParam("ATMCardNumber") String ATMCardNumber,
            @RequestParam("cvv") int cvv,
            @RequestParam("expireDate")LocalDate expireDate
    ){
        return sessionService.getATMSession(ATMCardNumber, cvv, expireDate);
    }

    @PostMapping("/getVerifiedSession")
    public ResponseEntity<String> getVerifiedSession(
            @RequestParam("ATMSessionId") String sessionId,
            @RequestParam("pin") String pin
    ){
        return sessionService.getVerifiedSession(sessionId , pin);
    }

    @PostMapping("/getBalance")
    public ResponseEntity<String> getBalance(
            @RequestParam("sessionId") String sessionId
            ){
        return atmService.getBalance(sessionId);
    }

    @PostMapping("/getPinChangeSession")
    public ResponseEntity<String> getPinChangingSession(
            @RequestParam("sessionId") String sessionId,
            @RequestParam("accountNo") String accountNo,
            @RequestParam("phoneNo") BigInteger phoneNo
    ){
        return sessionService.getPinChangeSession(sessionId, accountNo, phoneNo);
    }

    @PostMapping("/changePin")
    public ResponseEntity<String> changePin(
            @RequestParam("sessionId") String sessionId ,
            @RequestParam("newPin") String mPin)
    {
        return atmService.changePin(sessionId, mPin);
    }


}
