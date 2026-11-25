package com.atlas.bank.transaction.service.listener;

import com.atlas.bank.transaction.service.event.TransactionExecutedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class NotificationListener {

  @EventListener
  public void onTrasactionExecuted(TransactionExecutedEvent event) {

    log.info(
        "Enviando comprobannt3e de {} por ${} -Trasacccion #{}",
        event.type(),
        event.amount(),
        event.transactionId());
  }
}
