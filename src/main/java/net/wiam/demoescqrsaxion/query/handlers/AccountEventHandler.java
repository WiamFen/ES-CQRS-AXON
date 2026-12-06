package net.wiam.demoescqrsaxion.query.handlers;

import lombok.extern.slf4j.Slf4j;
import net.wiam.demoescqrsaxion.enums.OperationType;
import net.wiam.demoescqrsaxion.events.*;
import net.wiam.demoescqrsaxion.query.entities.Account;
import net.wiam.demoescqrsaxion.query.entities.AccountOperation;
import net.wiam.demoescqrsaxion.query.repositories.AccountRepository;
import net.wiam.demoescqrsaxion.query.repositories.OperationRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AccountEventHandler {
    private OperationRepository operationRepository;
    private AccountRepository accountRepository;

    private QueryUpdateEmitter queryUpdateEmitter;

    public AccountEventHandler(OperationRepository operationRepository, AccountRepository accountRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.operationRepository = operationRepository;
        this.accountRepository = accountRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(AccountCreatedEvent event, EventMessage eventMessage) {
        log.info("================== Query Side AccountCreatedEvent Received =========================");
        Account account = Account
                .builder()
                .id(event.getAccountId())
                .balance(event.getInitialBalance())
                .status(event.getStatus())
                .currency(event.getCurrency())
                .createdAt(eventMessage.getTimestamp())
                .build();
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountActivatedEvent event){
        log.info("================ Query Side AccountActivatedEvent Received ================");
        Account account = accountRepository.findById(event.getAccountId()).get();
        account.setStatus(event.getStatus());
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountUpdateStatusEvent event){
        log.info("================ Query Side AccountUpdateStatusEvent Received ================");
        Account account = accountRepository.findById(event.getAccountId()).get();
        account.setStatus(event.getStatus());
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountDebitedEvent event, EventMessage eventMessage){
        log.info("================ Query Side AccountDebitedEvent Received ================");
        Account account = accountRepository.findById(event.getAccountId()).get();
        AccountOperation accountOperation = AccountOperation.builder()
                .amount(event.getAmount())
                .date(eventMessage.getTimestamp())
                .type(OperationType.DEBIT)
                .currency(event.getCurrency())
                .account(account)
                .build();
        operationRepository.save(accountOperation);
        account.setBalance(account.getBalance() - accountOperation.getAmount());
        accountRepository.save(account);
        queryUpdateEmitter.emit(e->true, accountOperation);
    }

    @EventHandler
    public void on(AccountCreditedEvent event, EventMessage eventMessage){
        log.info("================ Query Side AccountCreditedEvent Received ================");
        Account account = accountRepository.findById(event.getAccountId()).get();
        AccountOperation accountOperation = AccountOperation.builder()
                .amount(event.getAmount())
                .date(eventMessage.getTimestamp())
                .type(OperationType.CREDIT)
                .currency(event.getCurrency())
                .account(account)
                .build();
        operationRepository.save(accountOperation);
        account.setBalance(account.getBalance() + accountOperation.getAmount());
        accountRepository.save(account);
        queryUpdateEmitter.emit(e->true, accountOperation);
    }
}
