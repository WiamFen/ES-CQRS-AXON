package net.wiam.demoescqrsaxion.query.dto;

import net.wiam.demoescqrsaxion.query.entities.Account;
import net.wiam.demoescqrsaxion.query.entities.AccountOperation;

import java.util.List;

public record AccountStatementResponseDTO(Account account, List<AccountOperation> operations) {
}
