package com.atlas.bank.domain.model.account;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.atlas.bank.domain.exception.InsufficientFundsException;
import com.atlas.bank.domain.model.shared.Currency;
import com.atlas.bank.domain.model.shared.Email;
import com.atlas.bank.domain.model.shared.Money;

public class AccountDomainTest {

    private Account createAccountWithBalance(BigDecimal balanace) {

        return Account.builder()
                .id(1L)
                .accountNumber("ATL-001-0001-0001")
                .ownerName("Maria Garcia")
                .email(Email.of("maria@atlas.bank"))
                .type(AccountType.SAVINGS)
                .balance(Money.of(balanace, Currency.COP))
                .status(AccountStatus.ACTIVE)
                .build();
    }

    @Test
    @DisplayName("Debe depositar dinero correctamente")
    void should_deposit_money_test() {
       //Given
       Account account = createAccountWithBalance(new BigDecimal("1000"));
       Money deposit = Money.of(new BigDecimal("500"), Currency.COP);
       Money balanceAftereDepoisit= Money.of(new BigDecimal("1500"),Currency.COP);
       //When
       account.deposit(deposit);
       //Then
       assertEquals(
            balanceAftereDepoisit,
             account.getBalance() );
    }

    @Test
    @DisplayName("Retiro con fondos suficientes")
    void should_withdraw_enough_found_test(){
       //Given
       var account =  createAccountWithBalance( new BigDecimal("1000"));
       var withDraw = Money.of(new BigDecimal("300"), Currency.COP);
       var balanceAfterWithDraw = Money.of(new BigDecimal("700"), Currency.COP);
       //When
       account.withdraw(withDraw);
       //Then
       assertEquals(balanceAfterWithDraw, account.getBalance());
    }

    @Test
    @DisplayName("Retiro fallido por fondos insuficientes")
    void should_withdraw_not_enough_found_test(){
        //Given
        Account account = createAccountWithBalance(new BigDecimal("1000"));
        Money withdrawl = Money.of(new BigDecimal("1500"), Currency.COP);
        //When
        //Then
        assertThrows(InsufficientFundsException.class,
                () -> account.withdraw(withdrawl));
    }

    @Test
    @DisplayName("Deposito con monto negativo")
    void should_reject_deposit_with_negative_deposit_test(){
       //Given
       Account account = createAccountWithBalance(new BigDecimal("1000"));
       Money withdrawl = Money.of(new BigDecimal("-100"), Currency.COP);
       //When
       //Then
       assertThrows(IllegalArgumentException.class,
                    () -> account.deposit(withdrawl));
    }

    @Test
    @DisplayName("Debe inicializar con los valores por defecto")
    void should_initialized_defaults_test(){
        //Given
        Account account = Account.builder()
                .accountNumber("ATL-001-0001-0001")
                .ownerName("Maria Garcia")
                .email(Email.of("maria@atlas.bank"))
                .type(AccountType.CHEKING)
                .build();

         AccountStatus hopeStatus = AccountStatus.ACTIVE;
         Money hopeMoney = Money.zero( Currency.COP);
        //When
        account.initDefaults();
        //Then
        assertEquals(hopeStatus, account.getStatus());
        assertEquals(hopeMoney, account.getBalance());
        assertNotNull(account.getCreatedAt());
    }
}
