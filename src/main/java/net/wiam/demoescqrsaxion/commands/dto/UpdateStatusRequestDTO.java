package net.wiam.demoescqrsaxion.commands.dto;

import net.wiam.demoescqrsaxion.enums.AccountStatus;

public record UpdateStatusRequestDTO(String accountId, AccountStatus status) {
}
