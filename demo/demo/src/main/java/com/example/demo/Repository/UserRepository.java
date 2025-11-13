package com.example.demo.Repository;


import com.example.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User , String> {

    public User findByAccountNumber(String accountNumber);

    public User findByUserId(long userId);

    public Boolean existsByAccountNumber(String accountNumber);

    public Boolean existsByUserId(long userId );

    @Query("SELECT MAX(u.userId) FROM User u ")
    public Long findLastUser();
}
