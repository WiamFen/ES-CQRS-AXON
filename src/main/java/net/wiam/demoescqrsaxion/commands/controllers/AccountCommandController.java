package net.wiam.demoescqrsaxion.commands.controllers;

import net.wiam.demoescqrsaxion.commands.commands.AddAccountCommand;
import net.wiam.demoescqrsaxion.commands.commands.CreditAccountCommand;
import net.wiam.demoescqrsaxion.commands.commands.DebitAccountCommand;
import net.wiam.demoescqrsaxion.commands.commands.UpdateStatusCommand;
import net.wiam.demoescqrsaxion.commands.dto.AddNewAccountRequestDTO;
import net.wiam.demoescqrsaxion.commands.dto.CreditAccountRequestDTO;
import net.wiam.demoescqrsaxion.commands.dto.DebitAccountRequestDTO;
import net.wiam.demoescqrsaxion.commands.dto.UpdateStatusRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    public AccountCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDTO request) {
        CompletableFuture<String> response = commandGateway.send(new AddAccountCommand(
                UUID.randomUUID().toString(),
                request.initialBalance(),
                request.currency()
        ));
        return response;

    }

    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new CreditAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return response;
    }
    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new DebitAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return response;
    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateStatusRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new UpdateStatusCommand(
                request.accountId(),
                request.status()
        ));
        return response;
    }

    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception e) {
        return e.getMessage();
    }

    @GetMapping("/events/{accountId}")
    public Stream eventStore(@PathVariable String accountId) {
        return eventStore.readEvents(accountId.asStream());
    }
}
