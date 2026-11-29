package com.atlas.bank.infraestructure.adapter.out.persistence;

import com.atlas.bank.application.port.out.CustomerRepositoryPort;
import com.atlas.bank.domain.model.customer.Customer;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class JpaCustomerRepositoryAdapter implements CustomerRepositoryPort {

  private final SpringDataCustomerRepository customerRepository;
  private final CustomerPersistenceMapper mapper;

  @Override
  public Optional<Customer> findById(Long id) {
    return customerRepository.findById(id).map(mapper::toDomain);
  }

  @Override
  public Customer save(Customer customer) {
    customer.initDefaults();
    var entity = mapper.toJpaEntity(customer);
    var saved = customerRepository.save(entity);
    return mapper.toDomain(saved);
  }
}
