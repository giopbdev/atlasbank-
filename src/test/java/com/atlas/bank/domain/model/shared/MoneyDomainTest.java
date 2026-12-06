package com.atlas.bank.domain.model.shared;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class MoneyDomainTest {

    @Test
    @DisplayName("Debe sumar dos montos en la misma moneda")
    void should_add_same_currency() {
        // Given
        Money money = Money.of(new BigDecimal("1000"), Currency.COP);
        Money other = Money.of(new BigDecimal("1000"), Currency.COP);
        // When
        var addMoney = money.add(other);
        // Then
        assertEquals(Currency.COP, addMoney.getCurrency());
    }

    @Test
    @DisplayName("Se debe rechazar suma entre monedas distintas")
    void should_reject_not_equal_currency(){
        //Given
       Money money = Money.of(new BigDecimal("1000"), Currency.COP);
       Money usd = Money.of(new BigDecimal("1000"), Currency.ARS);
       //When
       //Then
        assertThrows(IllegalArgumentException.class,
               () -> money.add(usd));
    }

    @Test
    @DisplayName("Debe detectar montos negativos")
    void should_detect_negative_amount(){
        //Given
        Money negative = Money.of(new BigDecimal("-50"),Currency.COP);
        //When
        //Then
        assertTrue(negative.isNegative());

    }

    @Test
    @DisplayName("Debe comparar montos correctamente")
    void should_compare_amounts_ok_test(){
        //Given
        Money hundred = Money.of(BigDecimal.valueOf(100), Currency.COP);
        Money fifty = Money.of(BigDecimal.valueOf(50), Currency.COP);
        //When
        //Then
        assertTrue(hundred.isGreaterThan(fifty));
        assertTrue(fifty.isLessThan(hundred));
    }

    @Test
    @DisplayName("Money.zero debe tener monto zero")
    void should_create_zero_money(){
         //Given
         Money zero = Money.zero(Currency.COP);
         //When
         //Then
         assertEquals(new BigDecimal("0.00") , zero.getAmount());
         assertFalse(zero.isNegative());
    }


}
