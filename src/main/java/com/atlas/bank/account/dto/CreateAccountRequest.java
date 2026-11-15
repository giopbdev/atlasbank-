package com.atlas.bank.account.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class CreateAccountRequest {

    @NotBlank(message = "El numero de cuenta es obligatorio")
    private String accountNumber;

    @NotBlank(message = "El nombre del titular es obligatorio")
    private String ownerName;
    
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato valido")
    private String email;

    @NotBlank(message = "El tipo de cuenta es obligatorio")
    private String type; //SAVING, CHEKING 

    @PositiveOrZero(message = "El balance o el saldo no puede ser negativo")
    private BigDecimal balance;
    
}
