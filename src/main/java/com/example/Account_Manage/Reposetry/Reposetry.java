package com.example.Account_Manage.Reposetry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Account_Manage.Entity.Account;

@Repository
public interface Reposetry extends JpaRepository<Account, Long> {

}
