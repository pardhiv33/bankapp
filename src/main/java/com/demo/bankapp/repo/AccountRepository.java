package com.demo.bankapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.bankapp.bankapp.entity.Account;
@Repository
public interface AccountRepository extends JpaRepository<Account, Long>{

}

/*This syntax is called generics, and it tells Spring Data JPA 
which entity you're working with and what type of primary key (ID) it has.*/