package com.atlas.bank.infraestructure.adapter.out.persistence;

import com.atlas.bank.domain.model.customer.Customer;
import com.atlas.bank.domain.model.shared.Email;
import org.springframework.stereotype.Component;

@Component
public class CustomerPersistenceMapper {

  public Customer toDomain(CustomerJpaEntity entity) {
    if (entity == null) return null;
    return Customer.builder()
        .id(entity.getId())
        .name(entity.getName())
        .email(entity.getEmail() != null ? Email.of(entity.getEmail().getValue()) : null)
        .status(entity.getStatus())
        .createdAt(entity.getCreatedAt())
        .build();
  }

  public CustomerJpaEntity toJpaEntity(Customer customer) {
    if (customer == null) return null;
    return CustomerJpaEntity.builder()
        .id(customer.getId())
        .name(customer.getName())
        .email(customer.getEmail() != null ? EmailEntity.of(customer.getEmail().getValue()) : null)
        .status(customer.getStatus())
        .createdAt(customer.getCreatedAt())
        .build();
  }
}
