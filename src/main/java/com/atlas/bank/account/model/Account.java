package com.atlas.bank.account.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table (name = "tbl_account")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true) 
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(name="account_number", nullable = false, unique = true)
    private String accountNumber;
    
    @Column(name="owner_name", nullable = false)
    private String ownerName;
    
    @Column(name="account_email", nullable = false)
    private String email;
    
    @Column(name="account_type", length = 20)
    private String type; //SAVING, CHEKING 
    
    @Column(name="account_balance", nullable = false)
    private BigDecimal balance;
    
    @Column(name="account_status", nullable = false)
    private String status; //ACTIVE CLOSED, 
            
    @Column(name = "create_at", nullable = false, updatable = false)
    private LocalDateTime createAt;
    
    @PrePersist 
    public void prePersist() {
        this.createAt = LocalDateTime.now();
        if (status == null) {
            status = "ACTIVE";
        }
        if (balance  == null) {
            balance = BigDecimal.ZERO; 
        }
    }

}