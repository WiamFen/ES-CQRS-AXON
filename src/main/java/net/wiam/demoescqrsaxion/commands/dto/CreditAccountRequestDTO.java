package net.wiam.demoescqrsaxion.commands.dto;

public record CreditAccountRequestDTO(String accountId,double amount, String currency) {
}
