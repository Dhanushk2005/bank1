package com.example.demo.Service;

import com.example.demo.Entity.Transactions;
import com.example.demo.Entity.User;
import com.example.demo.Repository.TransactionsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionsRepository transactionsRepository;


    public ResponseEntity<List<Transactions>> findAllTransactions(){
        return ResponseEntity.ok(transactionsRepository.findByOrderByTransactionIdDesc());
    }

    public ResponseEntity<List<Transactions>> findAllTransactions(User user){
        return ResponseEntity.ok(transactionsRepository.findByUserOrderByTransactionIdDesc(user));
    }

    public ResponseEntity<List<Transactions>> findTop5Transactions(User user){
        return ResponseEntity.ok(transactionsRepository.findTop5ByUserOrderByTransactionIdDesc(user));
    }

    public ResponseEntity<List<Transactions>> findTop10Transactions(User user){
        return ResponseEntity.ok(transactionsRepository.findTop10ByUserOrderByTransactionIdDesc(user));
    }
}
