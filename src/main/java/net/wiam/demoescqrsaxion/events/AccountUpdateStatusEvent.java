package net.wiam.demoescqrsaxion.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.wiam.demoescqrsaxion.enums.AccountStatus;

@Getter @AllArgsConstructor @NoArgsConstructor
public class AccountUpdateStatusEvent {
    private String accountId;
    private AccountStatus status;
}
