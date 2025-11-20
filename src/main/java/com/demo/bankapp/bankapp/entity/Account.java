package com.demo.bankapp.bankapp.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "account")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long account_number;

    @Column(name = "account_holder_name")
    @NotBlank(message = "Account holder name is required")
    @Size(max = 100, message = "Name must be at most 100 characters")
    @Pattern(regexp = "[A-Z][a-z]+( [A-Z][a-z]+)*", message = "Name must start with a capital letter and contain only letters")
    private String account_holder_name;

    @Column(name = "account_balance")
    @NotNull(message = "Account balance is required")
    @Min(value = 1000, message = "Account balance must be at least 1000")
    private Double account_balance;

    @Column(name = "account_type")
    @NotBlank(message = "Account type is required")
    private String accountType;



//    @NotNull(message = "service type is required")
//    @ManyToOne
//    @JoinColumn(name="service_code",referencedColumnName = "serviceCode")
//    private AccountServiceDetails serviceDetails;
    
    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AccountServiceDetails> services = new ArrayList<>();

    // Helper to maintain both sides of the relationship
    public void addService(AccountServiceDetails service) {
        service.setAccount(this); // sets the reverse reference
        this.services.add(service);
    }

}

