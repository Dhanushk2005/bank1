package com.example.demo.Repository;


import com.example.demo.Entity.Transactions;
import com.example.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionsRepository extends JpaRepository<Transactions , Long> {

    public List<Transactions> findByOrderByTransactionIdDesc();

    public List<Transactions> findByUserOrderByTransactionIdDesc(User user);

    public List<Transactions> findTop5ByUserOrderByTransactionIdDesc(User user);

    public List<Transactions> findTop10ByUserOrderByTransactionIdDesc(User user);

}
