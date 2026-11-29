package com.atlas.bank.infraestructure.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
@EqualsAndHashCode
public class EmailEntity {

  @Column(nullable = false, length = 20)
  private String value;

  private static String VALID_EMAIL = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";

  private EmailEntity(String value) {

    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("El email es obligatorio");
    }

    var isValidEmail = value.matches(VALID_EMAIL);
    if (!isValidEmail) {
      throw new IllegalArgumentException("El email %s no tiene un formato valido".formatted(value));
    }
    this.value = value.toLowerCase().trim();
  }

  public static EmailEntity of(String email) {
    return new EmailEntity(email);
  }

  @Override
  public String toString() {
    return "Email [value=" + value + "]";
  }
}
