package com.atlas.bank.account.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table (name = "tbl_account")
@Data
@NoArgsConstructor
@AllArgsConstructor 
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accountNumber;
    private String ownerName;
    private String email;
    private String type; //SAVING, CHEKING 
    private BigDecimal balance;
    private String status; //ACTIVE CLOSED, 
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