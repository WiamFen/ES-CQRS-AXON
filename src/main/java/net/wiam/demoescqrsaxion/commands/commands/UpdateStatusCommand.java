package net.wiam.demoescqrsaxion.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.wiam.demoescqrsaxion.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor @NoArgsConstructor
public class UpdateStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private AccountStatus status;
}
