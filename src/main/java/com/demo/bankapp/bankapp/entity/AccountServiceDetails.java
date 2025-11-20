package com.demo.bankapp.bankapp.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "account_service_details")
@Data
public class AccountServiceDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // for MySQL auto-increment
    private Long serviceCode;
    
     
    private String serviceName;
    private double minimumBal;
    private String accountType;  // personal, savings, fixed
    
//  @OneToMany(mappedBy = "serviceDetails")
//  private List<Account> accounts;
    
    @ManyToOne
    @JoinColumn(name = "account_number") // FK column
    private Account account;

}
